async function checkPassword(){

    let password =
    document.getElementById("password").value;

    let response = await fetch(
    "https://YOUR-BACKEND.onrender.com/check",

    {
        method: "POST",

        headers:{
            "Content-Type":"text/plain"
        },

        body: password
    });

    let result = await response.text();

    document.getElementById("result").innerHTML = result;
}