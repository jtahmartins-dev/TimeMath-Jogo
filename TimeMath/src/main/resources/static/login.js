async function login() {
	const nome = document.getElementById("nome").value;
	const senha = document.getElementById("senha").value;

	const response = await fetch("http://localhost:8080/jogador/login", {
		method: "POST",
		headers: {
			"Content-Type": "application/json"
		},
		body: JSON.stringify({
			nome: nome,
			senha: senha
		})
	});

	const sucesso = await response.json();

	if (sucesso) {

		window.location.href = "fase1.html";
	} else {
		document.getElementById("erro").innerText = "Login inválido ❌";
	}
}