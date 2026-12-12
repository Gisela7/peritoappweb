const formPerito = document.getElementById("formPerito");

formPerito.addEventListener("submit", async function (event) {

    event.preventDefault();

    const nome = document.getElementById("nome").value.trim();
    const cpf = document.getElementById("cpf").value.trim();
    const email = document.getElementById("email").value.trim();
    const banco = document.getElementById("banco").value.trim();
    const agencia = document.getElementById("agencia").value.trim();
    const conta = document.getElementById("conta").value.trim();

    if (nome === "" || cpf === "" || email === "" ||
            banco === "" || agencia === "" || conta === "") {

        alert("Preencha todos os campos!");
        return;
    }

    const cpfNumeros = cpf.replace(/\D/g, "");

    if (cpfNumeros.length !== 11) {
        alert("Digite um CPF válido com 11 números!");
        return;
    }

    const formatoEmail = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;

    if (!formatoEmail.test(email)) {
        alert("Digite um e-mail válido!");
        return;
    }

    const perito = {
        nome: nome,
        cpf: cpfNumeros,
        email: email,
        banco: banco,
        agencia: agencia,
        conta: conta
    };

    try {

        const resposta = await fetch("/api/peritos/cadastro", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(perito)
        });

        const resultado = await resposta.text();

        if (!resposta.ok) {
            alert("Erro no cadastro: " + resultado);
            return;
        }

        alert("Perito cadastrado com sucesso!");

        formPerito.reset();

    } catch (erro) {

        alert("Não foi possível conectar ao servidor.");
        console.error("Erro:", erro);

    }

});