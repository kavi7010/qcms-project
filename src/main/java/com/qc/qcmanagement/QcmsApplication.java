package com.qc.qcmanagement;

import com.qc.qcmanagement.model.InspectionRecord;
import com.qc.qcmanagement.repository.InspectionRecordRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDateTime;

@SpringBootApplication
public class QcmsApplication {

    public static void main(String[] args) {
        SpringApplication.run(QcmsApplication.class, args);

    }

    }
