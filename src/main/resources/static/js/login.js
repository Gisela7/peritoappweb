const formLogin = document.getElementById("formLogin");

formLogin.addEventListener("submit", async function (event) {

    event.preventDefault();

    const email = document.getElementById("email").value.trim();
    const senha = document.getElementById("senha").value.trim();

    if (email === "" || senha === "") {
        alert("Preencha todos os campos!");
        return;
    }

    const formatoEmail = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;

    if (!formatoEmail.test(email)) {
        alert("Digite um e-mail válido!");
        return;
    }

    if (senha.length < 6) {
        alert("A senha deve ter pelo menos 6 caracteres!");
        return;
    }
    const dadosLogin = {
        email: email,
        senha: senha
    };

    try {

        const resposta = await fetch("/api/usuarios/login", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(dadosLogin)
        });

        const resultado = await resposta.text();

        if (!resposta.ok) {
            alert("Erro no login: " + resultado);
            return;
        }

        const usuario = JSON.parse(resultado);

        alert("Login realizado com sucesso! Bem-vindo(a), " + usuario.nome + "!");
        
        sessionStorage.setItem("usuarioLogado", JSON.stringify(usuario));
        
        window.location.href = "dashboard.html";

    } catch (erro) {

        alert("Não foi possível conectar ao servidor.");

        console.error("Erro:", erro);
    }

});