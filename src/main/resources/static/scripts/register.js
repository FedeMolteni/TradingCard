document.addEventListener('DOMContentLoaded', function () {
    const username = document.getElementById('username');
    const name = document.getElementById('name');
    const surname = document.getElementById('lastname');
    const password = document.getElementById('password');
    const confirmPassword = document.getElementById('confirmPassword');
    const submitBtn = document.getElementById('submitBtn');

    function isValidName(value) {
        return /^[A-Za-zÀ-ÖØ-öø-ÿ\s'-]+$/.test(value);
    }

    function setValidationState(input, isValid) {
        input.classList.remove('is-valid', 'is-invalid');
        input.classList.add(isValid ? 'is-valid' : 'is-invalid');
    }

    function validateForm() {
        const usernameValid = username.value.trim() !== '';
        const nameValid = isValidName(name.value.trim());
        const surnameValid = isValidName(surname.value.trim());
        const passwordValid = password.value.length >= 8 && password.value.length <= 20;
        const passwordsMatch = password.value === confirmPassword.value && passwordValid;

        setValidationState(username, usernameValid);
        setValidationState(name, nameValid);
        setValidationState(surname, surnameValid);
        setValidationState(password, passwordValid);
        setValidationState(confirmPassword, passwordsMatch);

        if (usernameValid && nameValid && surnameValid && passwordValid && passwordsMatch) {
            submitBtn.style.display = 'inline-block';
        } else {
            submitBtn.style.display = 'none';
        }
    }

    [username, name, surname, password, confirmPassword].forEach(input => {
        input.addEventListener('input', validateForm);
    });
});
