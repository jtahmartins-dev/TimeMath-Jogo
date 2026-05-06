package com.hyan.br.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "tb_jogo")
public class Jogo {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idJogo;

	private int fase;
	private int codCorreto;

	public Jogo() {
	}

	public Jogo(Long idJogo, int fase, int codCorreto) {
		this.idJogo = idJogo;
		this.fase = fase;
		this.codCorreto = codCorreto;
	}

	public Long getIdJogo() {
		return idJogo;
	}

	public void setIdJogo(Long idJogo) {
		this.idJogo = idJogo;
	}

	public int getFase() {
		return fase;
	}

	public void setFase(int fase) {
		this.fase = fase;
	}

	public int getCodCorreto() {
		return codCorreto;
	}

	public void setCodCorreto(int codCorreto) {
		this.codCorreto = codCorreto;
	}
}