const formCadastro = document.getElementById("formCadastro");

formCadastro.addEventListener("submit", async function(event) {

    event.preventDefault();

    const nome = document.getElementById("nome").value.trim();
    const email = document.getElementById("email").value.trim();
    const senha = document.getElementById("senha").value.trim();
    const confirmarSenha = document.getElementById("confirmarSenha").value.trim();

    // Verificar campos obrigatórios
    if (nome === "" || email === "" || senha === "" || confirmarSenha === "") {
        alert("Preencha todos os campos!");
        return;
    }

    // Validar e-mail
    const formatoEmail = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;

    if (!formatoEmail.test(email)) {
        alert("Digite um e-mail válido!");
        return;
    }

    // Validar senha
    if (senha.length < 6) {
        alert("A senha deve ter pelo menos 6 caracteres!");
        return;
    }

    // Confirmar senha
    if (senha !== confirmarSenha) {
        alert("As senhas não coincidem!");
        return;
    }

    // Preparar dados para envio
    const usuario = {
        nome: nome,
        email: email,
        senha: senha,
        tipo: "USUARIO"
    };

    try {

        const resposta = await fetch("/api/usuarios/cadastro", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(usuario)
        });

        const resultado = await resposta.text();

        if (!resposta.ok) {
            alert("Erro no cadastro: " + resultado);
            return;
        }

        alert("Usuário cadastrado com sucesso!");

        formCadastro.reset();

    } catch (erro) {

        alert("Não foi possível conectar ao servidor.");

        console.error("Erro:", erro);
    }
    
});