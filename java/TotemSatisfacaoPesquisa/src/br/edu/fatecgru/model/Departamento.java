package br.edu.fatecgru.model;

public class Departamento {
	private int id;
	private String nomeDepartamento;
	
	public Departamento() {
		// TODO Auto-generated constructor stub
	}

	public Departamento(int id, String nomeDepartamento) {
		this.id = id;
		this.nomeDepartamento = nomeDepartamento;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNomeDepartamento() {
		return nomeDepartamento;
	}

	public void setNomeDepartamento(String nomeDepartamento) {
		this.nomeDepartamento = nomeDepartamento;
	}
}
