function validateForm() {
    let name = document.forms["regForm"]["name"].value.trim();
    let email = document.forms["regForm"]["email"].value.trim();
    let password = document.forms["regForm"]["password"].value.trim();

    if (name === "") {
        alert("Name is required!");
        return false;
    }

    if (!email.includes("@")) {
        alert("Invalid email!");
        return false;
    }

    if (password.length < 6) {
        alert("Password must be at least 6 characters!");
        return false;
    }

    return true;
}