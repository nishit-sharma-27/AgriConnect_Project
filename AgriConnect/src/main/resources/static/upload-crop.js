document.addEventListener("DOMContentLoaded", function() {
    const form = document.getElementById("uploadCropForm");

    if (form) {
        form.addEventListener("submit", function(event) {
            event.preventDefault(); // This stops the 405 Error!

            // Create FormData to handle text + file upload
            const formData = new FormData(form);

            fetch("http://localhost:9090/api/upload-crop", {
                method: "POST",
                body: formData
            })
            .then(response => {
                if (response.ok) {
                    return response.text().then(text => {
                        alert(text); // "Crop Uploaded Successfully!"
                        window.location.href = "index.html";
                    });
                } else {
                    return response.text().then(text => alert("Upload Failed: " + text));
                }
            })
            .catch(error => {
                console.error("Error:", error);
                alert("Could not connect to server.");
            });
        });
    } else {
        console.error("Form not found!");
    }
});