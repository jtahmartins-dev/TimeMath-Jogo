package com.hyan.br.services;

import java.util.List;



import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;



import com.hyan.br.entities.Jogador;

import com.hyan.br.repositories.JogadorRepository;



@Service

public class JogadorService {



    @Autowired

    private JogadorRepository jogadorRepository;



    // Criar jogador

    public Jogador salvar(Jogador jogador) {

        return jogadorRepository.save(jogador);

    }



    // Listar todos

    public List<Jogador> listarTodos() {

        return jogadorRepository.findAll();

    }



    // Buscar por ID

    public Jogador buscarPorId(Long id) {

        return jogadorRepository.findById(id)

                .orElseThrow(() -> new RuntimeException("Jogador não encontrado"));

    }



    // LOGIN simples

    public boolean login(String nome, String senha) {

        return jogadorRepository.findByNomeAndSenha(nome, senha).isPresent();

    }

    

    // UPDATE DA PONTUAÇÃO

    public Jogador atualizarPontuacao(Long id, int novaPontuacao) {



        Jogador jogador = jogadorRepository.findById(id)

                .orElseThrow(() -> new RuntimeException("Jogador não encontrado"));



        jogador.setPontuacao(novaPontuacao);



        return jogadorRepository.save(jogador);

    }



}