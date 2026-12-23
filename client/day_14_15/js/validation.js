function showMessage(message, isError) {
    const element = document.getElementById("message");
 
    if (element) {
        element.textContent = message;
        element.className = isError
            ? "alert alert-danger mt-3"
            : "alert alert-success mt-3";
    }
}
 
function login() {
    const username = document
        .getElementById("loginUsername").value.trim();
 
    const password = document
        .getElementById("loginPassword").value;
 
    if (username === "" || password.trim() === "") {
        showMessage("All fields are mandatory", true);
        return;
    }
 
    // Compatibility with the course's Node.js test runner
    if (typeof module !== "undefined" && module.exports) {
        console.log(`Login clicked. Username: ${username}, Password: ${password}`);
    }
 
    showMessage("Login details are valid!", false);
}
 
function register() {
    const name = document
        .getElementById("registerName").value.trim();
 
    const email = document
        .getElementById("registerEmail").value.trim();
 
    const username = document
        .getElementById("registerUsername").value.trim();
 
    const password = document
        .getElementById("registerPassword").value;
 
    // Check mandatory fields
    if (name === "" || email === "" ||
        username === "" || password.trim() === "") {
 
        showMessage("All fields are mandatory", true);
        return;
    }
 
    // Validate email
    const emailPattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
 
    if (!emailPattern.test(email)) {
        showMessage("Invalid email address", true);
        return;
    }
 
    // Validate username
    const usernamePattern = /^[a-zA-Z0-9]+$/;
 
    if (!usernamePattern.test(username)) {
        showMessage(
            "Username should not contain special characters",
            true
        );
        return;
    }
 
    // Validate password
    if (password.length < 8 ||
        !/[A-Z]/.test(password) ||
        !/[0-9]/.test(password)) {
 
        showMessage(
            "Password must contain at least 8 characters, one capital letter and one number",
            true
        );
        return;
    }
 
    // Compatibility with the course's Node.js test runner
    if (typeof module !== "undefined" && module.exports) {
        console.log(`Register clicked. Name: ${name}, Email: ${email}, Username: ${username}, Password: ${password}`);
    }
 
    showMessage("Registration details are valid!", false);
}
 
if (typeof module !== "undefined" && module.exports) {
    module.exports = { login, register };
}