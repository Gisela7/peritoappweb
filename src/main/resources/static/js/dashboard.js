const usuarioLogado = sessionStorage.getItem("usuarioLogado");

if (usuarioLogado) {
    const usuario = JSON.parse(usuarioLogado);

    document.getElementById("usuarioInfo").textContent =
            "Bem-vindo(a), " + usuario.nome + " | Perfil: " + usuario.tipo;

} else {
    alert("Você precisa realizar o login para acessar o sistema.");
    window.location.href = "login.html";
}

const linkSair = document.getElementById("linkSair");

linkSair.addEventListener("click", function (event) {
    event.preventDefault();

    sessionStorage.removeItem("usuarioLogado");

    alert("Sessão encerrada com sucesso!");

    window.location.href = "login.html";
});

async function carregarAlvaras() {

    const tabela = document.getElementById("tabelaAlvaras");

    try {

        const resposta = await fetch("/api/alvaras/listar");

        if (!resposta.ok) {
            throw new Error("Erro ao consultar os alvarás.");
        }

        const alvaras = await resposta.json();

        tabela.innerHTML = "";

        let total = alvaras.length;
        let pagos = 0;
        let pendentes = 0;

        alvaras.forEach(function (alvara) {

            const linha = document.createElement("tr");

            const data = String(alvara.dataAlvara).substring(0, 10);
            const partesData = data.split("-");
            const dataFormatada = partesData.length === 3
                    ? partesData[2] + "/" + partesData[1] + "/" + partesData[0]
                    : data;

            const valorFormatado = Number(alvara.valor).toLocaleString(
                    "pt-BR",
                    {
                        style: "currency",
                        currency: "BRL"
                    }
            );

            const situacao = alvara.pago ? "Sim" : "Não";

            if (alvara.pago) {
                pagos++;
            } else {
                pendentes++;
            }

            const valores = [
                alvara.nome,
                alvara.tipo,
                alvara.processo,
                valorFormatado,
                dataFormatada,
                situacao
            ];

            valores.forEach(function (valor) {
                const celula = document.createElement("td");
                celula.textContent = valor ?? "";
                linha.appendChild(celula);
            });

            const celulaAcoes = document.createElement("td");

            const botaoExcluir = document.createElement("button");
            botaoExcluir.textContent = "Excluir";
            botaoExcluir.classList.add("btn-excluir");

            botaoExcluir.addEventListener("click", function () {
                excluirAlvara(alvara.id);
            });

            celulaAcoes.appendChild(botaoExcluir);
            linha.appendChild(celulaAcoes);

            tabela.appendChild(linha);
        });

        document.getElementById("totalAlvaras").textContent = total;
        document.getElementById("alvarasPagos").textContent = pagos;
        document.getElementById("alvarasPendentes").textContent = pendentes;

        if (total === 0) {
            tabela.innerHTML =
                    '<tr><td colspan="6">Nenhum alvará cadastrado.</td></tr>';
        }

    } catch (erro) {

        alert("Não foi possível carregar os alvarás.");

        console.error("Erro:", erro);
    }
}

carregarAlvaras();

async function excluirAlvara(id) {

    const confirmar = confirm("Deseja realmente excluir este alvará?");

    if (!confirmar) {
        return;
    }

    try {

        const resposta = await fetch(`/api/alvaras/excluir/${id}`, {
            method: "DELETE"
        });

        const resultado = await resposta.text();

        if (!resposta.ok) {
            alert("Erro ao excluir alvará: " + resultado);
            return;
        }

        alert(resultado);

        carregarAlvaras();

    } catch (erro) {

        alert("Não foi possível conectar ao servidor.");

        console.error("Erro:", erro);
    }
}