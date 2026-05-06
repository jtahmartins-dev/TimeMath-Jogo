package com.hyan.br.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hyan.br.entities.Jogo;

public interface JogoRepository extends JpaRepository<Jogo, Long> {

}