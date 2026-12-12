const formAlvara = document.getElementById("formAlvara");

formAlvara.addEventListener("submit", async function(event) {

    event.preventDefault();
    
    const nome = document.getElementById("nome").value.trim();
    const tipo = document.getElementById("tipo").value;
    const processo = document.getElementById("processo").value.trim();
    const valor = document.getElementById("valor").value;
    const data = document.getElementById("data").value;
    const pago = document.getElementById("pago").value;
    
    if (nome === "" || tipo === "" || processo === "" ||
        valor === "" || data === "" || pago === "") {

        alert("Preencha todos os campos!");
        return;
    }
   
    const formatoProcesso =
        /^[0-9]{7}-[0-9]{2}\.[0-9]{4}\.[0-9]\.[0-9]{2}\.[0-9]{4}$/;

    if (!formatoProcesso.test(processo)) {
        alert("Digite o número do processo no formato correto!");
        return;
    }
    
    if (Number(valor) <= 0) {
        alert("Informe um valor válido!");
        return;
    }
    
    const alvara = {
        nome: nome,
        tipo: tipo,
        processo: processo,
        valor: Number(valor),
        dataAlvara: data,
        pago: pago === "Sim"
    };

    try {

        const resposta = await fetch("/api/alvaras/cadastro", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(alvara)
        });

        const resultado = await resposta.text();

        if (!resposta.ok) {
            alert("Erro no cadastro: " + resultado);
            return;
        }

        alert("Alvará cadastrado com sucesso!");

        formAlvara.reset();

    } catch (erro) {

        alert("Não foi possível conectar ao servidor.");

        console.error("Erro:", erro);
    }
});