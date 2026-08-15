function loginUser() {

    let username = document.getElementById("username").value;
    let password = document.getElementById("password").value;

    if (username === "madhu" && password === "12345") {

        document.getElementById("loginMessage").innerHTML =
            "Login Successful!";

    } else {

        document.getElementById("loginMessage").innerHTML =
            "Invalid Username or Password";

    }

    return false;
}