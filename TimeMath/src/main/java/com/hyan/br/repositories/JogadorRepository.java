package com.hyan.br.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hyan.br.entities.Jogador;

public interface JogadorRepository extends JpaRepository<Jogador, Long> {

    Optional<Jogador> findByNomeAndSenha(String nome, String senha);
    List<Jogador> findTop10ByPontuacaoIsNotNullOrderByPontuacaoDesc();

}