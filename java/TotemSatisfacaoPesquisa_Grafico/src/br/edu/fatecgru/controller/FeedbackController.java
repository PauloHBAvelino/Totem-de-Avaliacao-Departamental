package br.edu.fatecgru.controller;

import java.util.List;

import br.edu.fatecgru.dao.FeedbackDAO;
import br.edu.fatecgru.model.FeedbackDepartamento;
import br.edu.fatecgru.service.FeedbackService;

public class FeedbackController {
	
	private FeedbackService service = new FeedbackService();
	
	public List<FeedbackDepartamento> obterTotalPorDepartamento() {
	    return service.listarTotalPorDepartamento();
	}
	
	public List<FeedbackDepartamento> obterTotalPorPerguntaENota() {
	    return service.listarTotalPorPergunta();
	}
	
	public List<FeedbackDepartamento> obterListaDepartamentos() throws Exception {
	    return service.buscarListaDepartamentos();
	}

	public List<FeedbackDepartamento> obterListaPerguntas() throws Exception {
	    return service.buscarListaPerguntas();
	}	
}