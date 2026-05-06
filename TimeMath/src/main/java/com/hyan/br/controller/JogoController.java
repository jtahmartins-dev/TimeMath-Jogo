package com.hyan.br.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.hyan.br.entities.Jogo;
import com.hyan.br.services.JogoService;

@RestController
@RequestMapping("/jogo")
@CrossOrigin
public class JogoController {

	@Autowired
	private JogoService jogoService;

	// POST - criar jogo
	@PostMapping
	public Jogo criar(@RequestBody Jogo jogo) {
		return jogoService.salvar(jogo);
	}

	// GET - listar jogos
	@GetMapping
	public List<Jogo> listar() {
		return jogoService.listarTodos();
	}

	// GET - buscar por ID
	@GetMapping("/{id}")
	public Jogo buscar(@PathVariable Long id) {
		return jogoService.buscarPorId(id);
	}

	// POST - validar código
	@PostMapping("/{idJogo}/validar")
	public String validar(@PathVariable Long idJogo, @RequestParam String codigo) {

		return jogoService.validarCodigo(idJogo, codigo);
	}
}