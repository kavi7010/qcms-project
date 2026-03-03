package com.qc.qcmanagement.service;

import com.qc.qcmanagement.model.DefectPrediction;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class RoboflowDefectService {

    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${roboflow.api.url}")
    private String apiUrl;

    @Value("${roboflow.api.key}")
    private String apiKey;

    public List<DefectPrediction> detectDefects(byte[] imageBytes) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);

        // ✅ Prepare multipart request body
        MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
        body.add("file", new ByteArrayResource(imageBytes) {
            @Override
            public String getFilename() {
                return "upload.jpg";
            }
        });

        HttpEntity<MultiValueMap<String, Object>> requestEntity = new HttpEntity<>(body, headers);

        // ✅ Call Roboflow API
        Map<String, Object> response = restTemplate.postForObject(
                apiUrl + "?api_key=" + apiKey + "&confidence=0.1",
                requestEntity,
                Map.class
        );

        System.out.println("Roboflow raw response: " + response);

        // ✅ Parse predictions
        List<DefectPrediction> predictions = new ArrayList<>();
        if (response != null && response.containsKey("predictions")) {
            Object predictionsObj = response.get("predictions");
            if (predictionsObj instanceof List) {
                @SuppressWarnings("unchecked")
                List<Map<String, Object>> rawList = (List<Map<String, Object>>) predictionsObj;
                for (Map<String, Object> raw : rawList) {
                    DefectPrediction dp = new DefectPrediction();
                    dp.setDefectClass((String) raw.get("class"));
                    dp.setConfidence(((Number) raw.get("confidence")).doubleValue());
                    dp.setX(((Number) raw.get("x")).intValue());
                    dp.setY(((Number) raw.get("y")).intValue());
                    dp.setWidth(((Number) raw.get("width")).intValue());
                    dp.setHeight(((Number) raw.get("height")).intValue());
                    predictions.add(dp);
                }
            }
        }
        return predictions;
    }

    public Map<String, Object> getRawResponse(byte[] imageBytes) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);

        MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
        body.add("file", new ByteArrayResource(imageBytes) {
            @Override
            public String getFilename() {
                return "upload.jpg";
            }
        });

        HttpEntity<MultiValueMap<String, Object>> requestEntity = new HttpEntity<>(body, headers);

        return restTemplate.postForObject(
                apiUrl + "?api_key=" + apiKey,
                requestEntity,
                Map.class
        );
    }
}
