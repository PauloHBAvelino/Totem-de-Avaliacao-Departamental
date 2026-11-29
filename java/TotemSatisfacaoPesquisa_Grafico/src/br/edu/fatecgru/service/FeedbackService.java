package br.edu.fatecgru.service;

import java.util.ArrayList;
import java.util.List;
import br.edu.fatecgru.dao.FeedbackDAO;
import br.edu.fatecgru.model.FeedbackDepartamento;

public class FeedbackService {
    
	private FeedbackDAO dao;
	
    public FeedbackService() {
        try {
            this.dao = new FeedbackDAO();
        } catch (Exception e) {
            System.err.println("Erro ao conectar no banco pelo DAO: " + e.getMessage());
        }
    }

    public List<FeedbackDepartamento> listarTotalPorDepartamento() {
    	try {
            return dao.somaTotalporDepartamento();
        } catch (Exception e) {
            System.err.println("Erro no Service: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public List<FeedbackDepartamento> listarTotalPorPergunta() {
        try {
            return dao.somaTotaldaPergunta();
        } catch (Exception e) {
            System.err.println("Erro no Service: " + e.getMessage());
            return null;
        }
    } 

    public List<FeedbackDepartamento> buscarListaDepartamentos() {
    	try {
    		return dao.buscarDepartamento();
        } catch (Exception e) {
            System.err.println("Erro no Service: " + e.getMessage());
            return null;
        }
    }

    public List<FeedbackDepartamento> buscarListaPerguntas() {
    	try {
        	return dao.buscarPergunta();
        } catch (Exception e) {
            System.err.println("Erro no Service: " + e.getMessage());
            return null;
        }
    }
}