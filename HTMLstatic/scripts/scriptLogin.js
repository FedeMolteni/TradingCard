document.addEventListener("DOMContentLoaded", function () {
    const form = document.querySelector("form");

    form.addEventListener("submit", function (event) {
        event.preventDefault(); // Prevent form submission

        // Get form values
        const firstName = document.getElementById("first-name").value.trim();
        const lastName = document.getElementById("last-name").value.trim();
        const username = document.getElementById("username").value.trim();
        const password = document.getElementById("password").value;
        const confirmPassword = document.getElementById("confirm-password").value;

        // Regular expressions
        const nameRegex = /^[A-Za-z]+$/; // Only letters
        const usernameRegex = /^[A-Za-z0-9_]+$/; // Letters, numbers, underscore
        const passwordRegex = /^[A-Za-z0-9_]{8,15}$/; // 8-15 characters, same as username

        let errors = [];

        // Validate First Name
        if (!nameRegex.test(firstName)) {
            errors.push("First Name can only contain uppercase and lowercase letters.");
        }

        // Validate Last Name
        if (!nameRegex.test(lastName)) {
            errors.push("Last Name can only contain uppercase and lowercase letters.");
        }

        // Validate Username
        if (!usernameRegex.test(username)) {
            errors.push("Username can only contain letters, numbers, and underscores.");
        }

        // Validate Password
        if (!passwordRegex.test(password)) {
            errors.push("Password must be 8-15 characters long and contain only letters, numbers, and underscores.");
        }

        // Validate Confirm Password
        if (confirmPassword !== password) {
            errors.push("Confirm Password must match the Password.");
        }

        // Display Errors or Submit Form
        if (errors.length > 0) {
            alert(errors.join("\n")); // Show errors
        } else {
            alert("Registration Successful!"); // Replace with actual form submission logic
            form.submit();
        }
    });
});
