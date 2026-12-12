const tabelaPeritos = document.getElementById("tabelaPeritos");

async function carregarPeritos() {

    try {
        const resposta = await fetch("/api/peritos/listar");

        if (!resposta.ok) {
            throw new Error("Erro ao consultar os peritos.");
        }

        const peritos = await resposta.json();

        tabelaPeritos.innerHTML = "";

        if (peritos.length === 0) {
            tabelaPeritos.innerHTML =
                    '<tr><td colspan="5">Nenhum perito cadastrado.</td></tr>';
            return;
        }

        peritos.forEach(function (perito) {

            const linha = document.createElement("tr");

            const valores = [
                perito.id,
                perito.nome,
                perito.cpf,
                perito.email
            ];

            valores.forEach(function (valor) {
                const celula = document.createElement("td");
                celula.textContent = valor ?? "";
                linha.appendChild(celula);
            });

            const celulaAcoes = document.createElement("td");

            const botao = document.createElement("button");
            botao.className = "btn-excluir";
            botao.textContent = "Excluir";

            botao.addEventListener("click", function () {
                excluirPerito(perito.id);
            });

            celulaAcoes.appendChild(botao);
            linha.appendChild(celulaAcoes);

            tabelaPeritos.appendChild(linha);
        });

    } catch (erro) {
        alert("Não foi possível carregar a listagem de peritos.");
        console.error("Erro:", erro);
    }
}

async function excluirPerito(id) {

    const confirmar = confirm(
            "Deseja realmente excluir este perito?"
            );

    if (!confirmar) {
        return;
    }

    try {
        const resposta = await fetch(
                `/api/peritos/excluir/${id}`,
                {
                    method: "DELETE"
                }
        );

        const resultado = await resposta.text();

        if (!resposta.ok) {
            alert("Erro ao excluir perito: " + resultado);
            return;
        }

        alert(resultado);

        carregarPeritos();

    } catch (erro) {
        alert("Não foi possível conectar ao servidor.");
        console.error("Erro:", erro);
    }
}

carregarPeritos();