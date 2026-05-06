package com.hyan.br.entities;

import jakarta.persistence.Entity;

import jakarta.persistence.GeneratedValue;

import jakarta.persistence.GenerationType;

import jakarta.persistence.Id;

import jakarta.persistence.Table;



@Entity

@Table(name="tb_jogador")

public class Jogador {

	

	@Id

	@GeneratedValue(strategy = GenerationType.IDENTITY)

	private Long idJogador;

	private String nome;

	private String senha;

	private int pontuacao;

	

	

	

	

	public Jogador() {

		

	}



	public Jogador(Long idJogador, int pontuacao, String nome, String senha) {

		this.idJogador = idJogador;

		this.nome = nome;

		this.senha = senha;

		this.pontuacao = pontuacao;

	}



	public int getPontuacao() {

		return pontuacao;

	}



	public void setPontuacao(int pontuacao) {

		this.pontuacao = pontuacao;

	}



	public Long getIdJogador() {

		return idJogador;

	}



	public void setIdJogador(Long idJogador) {

		this.idJogador = idJogador;

	}



	public String getNome() {

		return nome;

	}



	public void setNome(String nome) {

		this.nome = nome;

	}



	public String getSenha() {

		return senha;

	}



	public void setSenha(String senha) {

		this.senha = senha;

	}

	

}