document.addEventListener("DOMContentLoaded", function() {
    const loginForm = document.querySelector("form");

    if(loginForm) {
        loginForm.addEventListener("submit", function(event) {
            event.preventDefault(); // Stop page reload

            const email = document.getElementById("email").value;
            const password = document.getElementById("password").value;

            fetch("http://localhost:9090/api/login-farmer", {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify({ email: email, password: password })
            })
            .then(response => {
                if(response.ok) {

                localStorage.setItem("userRole", "FARMER");

                    alert("Login Successful!");
                    window.location.href = "index.html"; // Redirect to Home Page
                } else {
                    alert("Invalid Email or Password");
                }
            })
            .catch(error => console.error("Error:", error));
        });
    }
});