	async function validar(fase, proximaPagina) {
	const codigo = document.getElementById("inputCodigo").value;

	const response = await fetch("http://localhost:8080/jogo");
	const jogos = await response.json();

	const jogoAtual = jogos.find(j => j.fase === fase);

	if (codigo === String(jogoAtual.codCorreto)) {
		tocarVideoAcerto(proximaPagina);
	} else {
		alert("ERRO ");
	}
}

function tocarVideoAcerto(proximaPagina) {
	const video = document.getElementById("videoAcerto");

	video.style.display = "block";
	video.play();

	video.onended = () => {
		window.location.href = proximaPagina;
	};
}