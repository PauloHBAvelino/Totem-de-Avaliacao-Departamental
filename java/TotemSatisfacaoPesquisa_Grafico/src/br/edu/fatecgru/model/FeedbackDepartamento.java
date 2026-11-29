package br.edu.fatecgru.model;

public class FeedbackDepartamento {
	private int idDepartamento;
	private int idPergunta;
	private int nota;
	private int totalDepartamento;
	private int totalPergunta;
	private String nomePergunta;
	private String nomeDerpartamento;
	
	public FeedbackDepartamento() {
		
	}
	
	public FeedbackDepartamento(int idDepartamento, int idPergunta, int nota, int totalDepartamento, int totalPergunta,  String nomePergunta, String nomeDerpartamento) {
		
		this.idDepartamento = idDepartamento;
		this.idPergunta = idPergunta;
		this.nota = nota;
		this.totalDepartamento = totalDepartamento;
		this.totalPergunta = totalPergunta;
		this.nomePergunta = nomePergunta;
		this.nomeDerpartamento = nomeDerpartamento;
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

	public int getTotalDepartamento() {
		return totalDepartamento;
	}

	public void setTotalDepartamento(int totalDepartamento) {
		this.totalDepartamento = totalDepartamento;
	}

	public int getTotalPergunta() {
		return totalPergunta;
	}

	public void setTotalPergunta(int totalPergunta) {
		this.totalPergunta = totalPergunta;
	}

	public String getNomePergunta() {
		return nomePergunta;
	}

	public void setNomePergunta(String nomePergunta) {
		this.nomePergunta = nomePergunta;
	}

	public String getNomeDerpartamento() {
		return nomeDerpartamento;
	}

	public void setNomeDerpartamento(String nomeDerpartamento) {
		this.nomeDerpartamento = nomeDerpartamento;
	}
	
}
