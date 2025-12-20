document.addEventListener("DOMContentLoaded", function() {

    const registerForm = document.getElementById("registerForm");

    if (registerForm) {
        registerForm.addEventListener("submit", function(event) {
            event.preventDefault(); // Stop default submission

            const nameInput = document.getElementById("name").value;
            const mobileInput = document.getElementById("mobile").value;
            const emailInput = document.getElementById("email").value;
            const passwordInput = document.getElementById("password").value;

            // FIX: Changed "repeatpassword" to "repeat-password" to match HTML
            const repeatPasswordInput = document.getElementById("repeat-password").value;
            const companyInput = document.getElementById("company").value;

            if (passwordInput !== repeatPasswordInput) {
                alert("Passwords do not match!");
                return;
            }

            const buyerData = {
                fullName: nameInput,
                mobileNumber: mobileInput,
                email: emailInput,
                password: passwordInput,
                companyName: companyInput
            };

            fetch("http://localhost:9090/api/register-buyer", {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify(buyerData)
            })
            .then(response => {
                if (response.ok) {
                    alert("Buyer Registration Successful!");
                    window.location.href = "buyer-login.html";
                } else {
                    return response.text().then(text => alert("Failed: " + text));
                }
            })
            .catch(error => console.error("Error:", error));
        });
    } else {
        console.error("Error: Could not find form with id 'registerForm'");
    }
});