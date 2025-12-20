document.addEventListener("DOMContentLoaded", function() {
    const userRole = localStorage.getItem("userRole");

    const searchBidsLink = document.getElementById("nav-search-bids");
    const uploadCropLink = document.getElementById("nav-upload-crop");
    const logoutLink = document.getElementById("nav-logout");

    // 1. Hide Everything First
    if (searchBidsLink) searchBidsLink.style.display = "none";
    if (uploadCropLink) uploadCropLink.style.display = "none";
    if (logoutLink) logoutLink.style.display = "none";

    // 2. Show based on Role
    if (userRole === "FARMER") {
        if (uploadCropLink) uploadCropLink.style.display = "inline-block";
        if (logoutLink) logoutLink.style.display = "inline-block";
    }
    else if (userRole === "BUYER") {
        if (searchBidsLink) searchBidsLink.style.display = "inline-block";
        if (logoutLink) logoutLink.style.display = "inline-block";
    }

    // 3. Logout Logic
    if (logoutLink) {
        logoutLink.addEventListener("click", function(e) {
            e.preventDefault();
            localStorage.clear(); // Delete the "role"
            alert("You have been logged out.");
            window.location.href = "index.html";
        });
    }
});