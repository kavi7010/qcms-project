document.getElementById("inspectionForm").addEventListener("submit", async function(e) {
    e.preventDefault();
    const formData = new FormData(this);

    try {
        const response = await fetch("/api/inspections/upload", {
            method: "POST",
            body: formData
        });
        if (!response.ok) throw new Error("Upload failed");
        const data = await response.json();
        document.getElementById("result").innerText =
            `Defect: ${data.defectType} (Confidence: ${data.confidence}%)`;
    } catch (err) {
        document.getElementById("result").innerText = "Error uploading inspection.";
    }
});
