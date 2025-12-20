document.addEventListener("DOMContentLoaded", function() {

    const registerForm = document.getElementById("registerForm");

    if (registerForm) {
        registerForm.addEventListener("submit", function(event) {
            event.preventDefault(); // Stop the default form submission (port 3000 logic)

            // 1. Get values from the HTML inputs
            const nameInput = document.getElementById("name").value;
            const mobileInput = document.getElementById("mobile").value;
            const emailInput = document.getElementById("email").value;
            const passwordInput = document.getElementById("password").value;
            const repeatPasswordInput = document.getElementById("repeatpassword").value;
            const companyInput = document.getElementById("company").value;

            // 2. Validate Password
            if (passwordInput !== repeatPasswordInput) {
                alert("Passwords do not match!");
                return;
            }

            // 3. Create the data object matching your Java 'farmer' class
            const farmerData = {
                fullName: nameInput,
                mobileNumber: mobileInput,
                email: emailInput,
                password: passwordInput,
                companyName: companyInput
            };

            console.log("Sending Data:", farmerData); // Debugging line

            // 4. Send the data to the Backend (Port 9090)
            fetch("http://localhost:9090/api/register-farmer", {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(farmerData)
            })
            .then(response => {
                if (response.ok) {
                    return response.text().then(text => {
                        alert(text); // Success message from Java
                        window.location.href = "farmer-login.html"; // Redirect to login
                    });
                } else {
                    return response.text().then(text => {
                        alert("Failed: " + text); // Error message from Java
                    });
                }
            })
            .catch(error => {
                console.error("Error:", error);
                alert("Could not connect to the server. Please check if the backend is running.");
            });
        });
    } else {
        console.error("Error: Could not find form with id 'registerForm'");
    }
});