package com.hyan.br.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hyan.br.entities.Jogo;
import com.hyan.br.repositories.JogoRepository;

@Service
public class JogoService {

	@Autowired
	private JogoRepository jogoRepository;
	
	// Criar jogo
	public Jogo salvar(Jogo jogo) {
		return jogoRepository.save(jogo);
	}

	// Listar todos
	public List<Jogo> listarTodos() {
		return jogoRepository.findAll();
	}

	// Buscar por ID
	public Jogo buscarPorId(Long id) {
		return jogoRepository.findById(id).orElseThrow(() -> new RuntimeException("Jogo não encontrado"));
	}

	public String validarCodigo(Long idJogo, String codigo) {

		Jogo jogo = jogoRepository.findById(idJogo).orElseThrow(() -> new RuntimeException("Jogo não encontrado"));

		if (String.valueOf(jogo.getCodCorreto()).equals(codigo)) {
			return "ACERTO";
		}

		return "ERRO";
	}
}