document.addEventListener("DOMContentLoaded", function () {
    const form = document.querySelector("form");

    const firstName = document.getElementById("first-name");
    const lastName = document.getElementById("last-name");
    const username = document.getElementById("username");
    const password = document.getElementById("password");
    const confirmPassword = document.getElementById("confirm-password");
    let submitButton = null;

    const nameRegex = /^[A-Za-z]+$/;  // Only letters
    const usernameRegex = /^[A-Za-z0-9_]+$/;  // Letters, numbers, underscore
    const passwordRegex = /^[A-Za-z0-9_]{8,15}$/;  // 8-15 characters, same as username

    // Function to validate fields and show feedback
    function validateField(field, regex) {
        if (regex.test(field.value.trim())) {
            field.classList.add("valid");
            field.classList.remove("invalid");
            return true;
        } else {
            field.classList.add("invalid");
            field.classList.remove("valid");
            return false;
        }
    }

    function validateConfirmPassword() {
        if (confirmPassword.value === password.value && passwordRegex.test(confirmPassword.value)) {
            confirmPassword.classList.add("valid");
            confirmPassword.classList.remove("invalid");
            return true;
        } else {
            confirmPassword.classList.add("invalid");
            confirmPassword.classList.remove("valid");
            return false;
        }
    }

    function checkFormValidity() {
        if (
            validateField(firstName, nameRegex) &&
            validateField(lastName, nameRegex) &&
            validateField(username, usernameRegex) &&
            validateField(password, passwordRegex) &&
            validateConfirmPassword()
        ) {
            if (!submitButton) {
                submitButton = document.createElement("button");
                submitButton.textContent = "Register";
                submitButton.type = "submit";
                submitButton.id = "submit-btn";
                form.appendChild(submitButton);

                submitButton.addEventListener("click", function (event) {
                    event.preventDefault();
                    alert("Account creation in progress");
                });
            }
        } else {
            if (submitButton) {
                submitButton.remove();
                submitButton = null;
            }
        }
    }

    firstName.addEventListener("input", checkFormValidity);
    lastName.addEventListener("input", checkFormValidity);
    username.addEventListener("input", checkFormValidity);
    password.addEventListener("input", checkFormValidity);
    confirmPassword.addEventListener("input", checkFormValidity);
});
