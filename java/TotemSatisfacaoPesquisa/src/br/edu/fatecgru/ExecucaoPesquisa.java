package br.edu.fatecgru;


import java.awt.EventQueue;

import br.edu.fatecgru.controller.PesquisaController;
import br.edu.fatecgru.dao.DepartamentoDAO;
import br.edu.fatecgru.dao.PerguntaDAO;
import br.edu.fatecgru.service.ArduinoService;
import br.edu.fatecgru.view.PesquisaTelas;

public class ExecucaoPesquisa {
    public static void main(String[] args) {

        try {
        	
        	DepartamentoDAO daoDepartamento = new DepartamentoDAO();
        	PerguntaDAO daoPergunta = new PerguntaDAO();
        	ArduinoService arduinoService = new ArduinoService();
        	
        	Runtime.getRuntime().addShutdownHook(new Thread(() -> {
        	    if (arduinoService != null) {
        	        arduinoService.desconectar();
        	    }
        	}));
        	    	
        	EventQueue.invokeLater(() -> {
        		PesquisaTelas telas = new PesquisaTelas();
        		PesquisaController controller = new PesquisaController(daoDepartamento, daoPergunta, arduinoService, telas);
	            controller.iniciar();
        	});
	                 
            System.out.println("\n[PRONTO] Aguardando comandos do hardware...");
            System.out.println("Pressione os botões no totem físico.");

        } catch (Exception e) {
            System.err.println("Erro ao iniciar o teste: " + e.getMessage());
            e.printStackTrace();
        }
    }
}