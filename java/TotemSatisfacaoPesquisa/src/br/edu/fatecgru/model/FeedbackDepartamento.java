package br.edu.fatecgru.model;

import java.time.LocalDate;

public class FeedbackDepartamento {
	private int idDepartamento;
	private int idPergunta;
	private int nota;
	private LocalDate dataResposta;
	
	public FeedbackDepartamento() {
		// TODO Auto-generated constructor stub
	}
	
	public FeedbackDepartamento(int idDepartamento, int idPergunta, int nota, LocalDate dataResposta) {
		this.idDepartamento = idDepartamento;
		this.idPergunta = idPergunta;
		this.nota = nota;
		this.dataResposta = dataResposta;
	}

	public int getIdDepartamento() {
		return idDepartamento;
	}

	public void setIdDepartamento(int idDepartamento) {
		this.idDepartamento = idDepartamento;
	}

	public int getIdPergunta() {
		return idPergunta;
	}

	public void setIdPergunta(int idPergunta) {
		this.idPergunta = idPergunta;
	}

	public int getNota() {
		return nota;
	}

	public void setNota(int nota) {
		this.nota = nota;
	}

	public LocalDate getDataResposta() {
		return dataResposta;
	}

	public void setDataResposta(LocalDate dataResposta) {
		this.dataResposta = dataResposta;
	}
}