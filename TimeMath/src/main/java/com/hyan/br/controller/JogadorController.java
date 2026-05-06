package com.hyan.br.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hyan.br.entities.Jogador;
import com.hyan.br.services.JogadorService;
import com.hyan.br.services.JogoService;



@RestController

@RequestMapping("/jogador")

@CrossOrigin

public class JogadorController {



    private final JogoService jogoService;



    @Autowired

    private JogadorService jogadorService;



    JogadorController(JogoService jogoService) {

        this.jogoService = jogoService;

    }



    @PostMapping

    public Jogador criarJogador(@RequestBody Jogador jogador) {

        return jogadorService.salvar(jogador);

    }



    @GetMapping

    public List<Jogador> listar() {

        return jogadorService.listarTodos();

    }



    @GetMapping("/{id}")

    public Jogador buscarPorId(@PathVariable Long id) {

        return jogadorService.buscarPorId(id);

    }



    @PostMapping("/login")

    public boolean login(@RequestBody Jogador jogador) {

        return jogadorService.login(jogador.getNome(), jogador.getSenha());

    }

    

    @PutMapping("/{id}/pontuacao")

    public Jogador atualizarPontuacao(

            @PathVariable Long id,

            @RequestBody Jogador jogador) {



        return jogadorService.atualizarPontuacao(

                id,

                jogador.getPontuacao());

    }

}