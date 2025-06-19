document.addEventListener("DOMContentLoaded", function () {

    let form = document.getElementById("form__register");
    let container = document.querySelector("#form__register");

    let nameRegex = /^[a-zA-Z]+$/;
    let usernameRegex = /^[a-zA-Z0-9_]+$/;
    let passwordRegex = /^[a-zA-Z0-9_]{8,15}$/;

    let submitButton = document.createElement("button");
    submitButton.textContent = "Register";
    submitButton.type = "submit";
    submitButton.className = "btn btn-primary";
    submitButton.style.display = "none";

    container.appendChild(submitButton);

    // Function to validate the form
    function validateForm() {
        let firstName = document.getElementById("firstName").value;
        let lastName = document.getElementById("lastName").value;
        let username = document.getElementById("username").value;
        let password = document.getElementById("password").value;
        let passwordConfirm = document.getElementById("passwordConfirm").value;

        let firstNameValid = nameRegex.test(firstName);
        let lastNameValid = nameRegex.test(lastName);
        let usernameValid = usernameRegex.test(username);
        let passwordValid = passwordRegex.test(password);
        let passwordMatch = password == passwordConfirm;

        if (firstNameValid && lastNameValid && usernameValid && passwordValid && passwordMatch) {
            submitButton.style.display = "block";
        } else {
            submitButton.style.display = "none";
        }
    }

    document.querySelectorAll(".form__input").forEach(function (input) {
        input.addEventListener("input", validateForm);
    });


    form.addEventListener("submit", function (event) {
        event.preventDefault();
        alert("Registration successful!");
        form.reset();
        submitButton.style.display = "none";
        location.href = "/register";
    });


    /*
    // Function to show password
    function togglePasswordVisibility(passwordFieldId, toggleButtonId) {
        const passwordField = document.getElementById(passwordFieldId);
        const toggleButton = document.getElementById(toggleButtonId);
        const icon = toggleButton.querySelector("i");

        toggleButton.addEventListener("click", function() {
            if (passwordField.type === "password") {
                passwordField.type = "text";
                icon.classList.remove("fa-eye-slash");
                icon.classList.add("fa-eye");
            } else {
                passwordField.type = "password";
                icon.classList.remove("fa-eye");
                icon.classList.add("fa-eye-slash");
            }
        });
    }

    // Enable the toggle for password and confirm password fields
    togglePasswordVisibility("password", "togglePassword");
    togglePasswordVisibility("passwordConfirm", "togglePasswordConfirm");
    */
});
