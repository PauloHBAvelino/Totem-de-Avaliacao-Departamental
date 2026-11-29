package br.edu.fatecgru.controller;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import br.edu.fatecgru.dao.DepartamentoDAO;
import br.edu.fatecgru.dao.FeedbackDAO;
import br.edu.fatecgru.dao.PerguntaDAO;
import br.edu.fatecgru.model.Pergunta;
import br.edu.fatecgru.model.Departamento;
import br.edu.fatecgru.model.FeedbackDepartamento;
import br.edu.fatecgru.service.ArduinoService;
import br.edu.fatecgru.view.PesquisaTelas;

public class PesquisaController {
	private EstadoTotem estadoTotem = EstadoTotem.INICIO;
	private StringBuilder entrada = new StringBuilder();
	private final String[] textoNotas = {"CRÍTICO", "PÉSSIMO", "RUIM", "INSATISFATÓRIO", "REGULAR", "BOM", "ÓTIMO", "EXCELENTE", "PERFEITO"};
	private Departamento dep;
	private int indicePerguntaAtual = 0; 
	
	private List<FeedbackDepartamento> respostas = new ArrayList<FeedbackDepartamento>();
	private List<Pergunta> perguntas;
	
	private final ArduinoService arduinoService;
	private final PerguntaDAO daoPergunta;
	private final DepartamentoDAO daoDepartamento;
	private final PesquisaTelas telas;
	
	public PesquisaController(DepartamentoDAO daoDepartamento, PerguntaDAO daoPergunta, ArduinoService arduinoService, PesquisaTelas telas) {
		this.daoPergunta = daoPergunta;
		this.daoDepartamento = daoDepartamento;
		this.arduinoService = arduinoService;
		this.telas = telas;
	}

	public void iniciar() {
		try 
		{
			perguntas = daoPergunta.obterPerguntas();
			arduinoService.setComando(this::botaoPressionado);
			arduinoService.conectar();
			telas.aoFecharJanela(this::encerrarAplicacao);
			telas.setVisible(true);
			
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}
	
	private void botaoPressionado(String botao) {
		
		switch (estadoTotem) {
		
			case INICIO:
				estadoTotem = EstadoTotem.DEPARTAMENTO;
				telas.avancarTela();
				arduinoService.enviarComandoParaArduino("PROXIMO");
				break;
				
			case DEPARTAMENTO:
				entradaDepartamento(botao);
				break;
			
			case PERGUNTAS:
				receberResposta(botao);
				break;
				
			case CONFIRMACAO:
				confirmarEnvioRespostas(botao);
				break;
				
			case FINAL:
				// Tá aqui só por obrigação
				break;
				
		}
	}
	
	private void entradaDepartamento(String input) {
		
		switch (input) {
			
			case "#":
				if (dep == null) {
					
					if (entrada.length() == 2)
						telas.mostrarErroDepartamento("Departamento não existe");
					else telas.mostrarErroDepartamento("Departamento não preenchido!");
						
					arduinoService.enviarComandoParaArduino("ERRO");
					break;
				}
				
				estadoTotem = EstadoTotem.PERGUNTAS;
				entrada.setLength(0);
				arduinoService.enviarComandoParaArduino("PROXIMO");
				mandarPergunta();
				telas.avancarTela();
				
				break;
				
				
			case "*":
				if (entrada.length() > 0) {
					entrada.deleteCharAt(entrada.length() - 1);
					telas.mostrarIdDepartamento(entrada.toString());
					dep = null;
					telas.mostrarDepartamento(dep); 
					arduinoService.enviarComandoParaArduino("ANTERIOR");
				}
				
				break;
			
				
			default:
				
				if (input == null || input.isEmpty())
					return;
				
				if (entrada.length() < 2 && input.length() == 1) {
					entrada.append(input);
					arduinoService.enviarComandoParaArduino("SELECIONAR");
					telas.mostrarIdDepartamento(entrada.toString());
				} else {
					
					if (entrada.length() >= 2) 
						telas.mostrarErroDepartamento("Campo cheio!");
					
					arduinoService.enviarComandoParaArduino("ERRO");
					
					break;
				}
				
				if (entrada.length() == 2) {
					int id = Integer.parseInt(entrada.toString());
					
					try
					{		
						if ((dep = daoDepartamento.procurarDepartamento(id)) != null)
							telas.mostrarDepartamento(dep);
						else {
							telas.mostrarErroDepartamento("Departamento não existe!");
							arduinoService.enviarComandoParaArduino("ERRO");
						}
					} catch (Exception e) {
						System.out.println("Erro ao buscar departamentos: " + e.getMessage());
					}
				}

				break;
		}
	}
	
	private void mandarPergunta() {
		try
		{
			Pergunta perguntaAtual = perguntas.get(indicePerguntaAtual);
			boolean perguntaNova = indicePerguntaAtual >= respostas.size();
			
			telas.mostrarTelaPergunta(indicePerguntaAtual, perguntaAtual.getTexto(), perguntas.size());
			
			if (perguntaNova) {
				telas.mostrarNotaResposta("");
				telas.mostrarGrauResposta("");
			} else {
				FeedbackDepartamento respostaAtual = respostas.get(indicePerguntaAtual);
				telas.mostrarNotaResposta(String.valueOf(respostaAtual.getNota()));
				telas.mostrarGrauResposta(textoNotas[respostaAtual.getNota() - 1]);
			}
			
		} catch (IndexOutOfBoundsException e) {
			System.out.println("Erro: índice de pergunta é inexistente");
		}
		
	}
	
	private void receberResposta(String input) {
		
		switch (input)
		{
				case "#":
					
					if (indicePerguntaAtual >= respostas.size()) {
						telas.mostrarErroResposta("Nota não preenchida!");
						arduinoService.enviarComandoParaArduino("ERRO");
						break;
					}
					
					arduinoService.enviarComandoParaArduino("PROXIMO");
					
					if (indicePerguntaAtual >= perguntas.size() - 1) {
						estadoTotem = EstadoTotem.CONFIRMACAO;
						telas.avancarTela();
						break;
					}
					
					indicePerguntaAtual++;
					mandarPergunta();
					
					break;
					
				case "*":
					
					if (indicePerguntaAtual == 0) {
						respostas.clear();
						entrada.setLength(0);
						entrada.append(String.format("%02d", dep.getId()));
						estadoTotem = EstadoTotem.DEPARTAMENTO;
						telas.voltarTela();
						telas.mostrarIdDepartamento(entrada.toString());
						telas.mostrarDepartamento(dep);
					} 
					else {
						indicePerguntaAtual--;
						mandarPergunta();
					}
					
					arduinoService.enviarComandoParaArduino("ANTERIOR");
					
					break;
					
				case "0":	
					// Só pra receber o 0 e não fazer nada
					break;
					
				default:
					
					if (input == null || input.isEmpty())
						return;
					
					if (entrada.length() < 1 && input.length() == 1 && !input.equals("0")) {
						entrada.append(input);
						arduinoService.enviarComandoParaArduino("SELECIONAR");
					
					if (entrada.length() == 1) {			
						
						int nota = Integer.parseInt(entrada.toString());
						
						guardarResposta(nota);
						
						telas.mostrarNotaResposta(input);
						telas.mostrarGrauResposta(textoNotas[nota - 1]);
						
						entrada.setLength(0);
					}
					
					break;
				}
		}
	}
	
	private void confirmarEnvioRespostas(String input) {
				
		switch (input)
		{
			case "#":		
				try 
				{
					FeedbackDAO daoFeedback = new FeedbackDAO();
					
					daoFeedback.salvar(respostas);
					estadoTotem = EstadoTotem.FINAL;
					arduinoService.enviarComandoParaArduino("FINALIZAR");
					
					telas.avancarTela();
					
					reiniciarPesquisa();
					
				} catch (Exception e) {
					System.out.println("Erro ao enviar respostas: " + e.getMessage());
				}
				break;
					
			case "*":
				estadoTotem = EstadoTotem.PERGUNTAS;
				telas.voltarTela();
				mandarPergunta();
				arduinoService.enviarComandoParaArduino("ANTERIOR");
				break;
				
		}
	} 
	
	private void guardarResposta(int nota) {
		
	    FeedbackDepartamento f;
	    	
	    if (indicePerguntaAtual >= respostas.size()) {
	    	f = new FeedbackDepartamento();
	    	
	    	f.setIdDepartamento(dep.getId());
	    	f.setIdPergunta(perguntas.get(indicePerguntaAtual).getId());
	    	f.setNota(nota);
	    	f.setDataResposta(LocalDate.now());
	    	
			respostas.add(f);
	    } else respostas.get(indicePerguntaAtual).setNota(nota);
	}
	
	public void reiniciarPesquisa() {
		respostas.clear();
		indicePerguntaAtual = 0;
		dep = null;
		entrada.setLength(0);
		estadoTotem = EstadoTotem.INICIO;
		telas.voltarProInicio();
	}
	
	private void encerrarAplicacao() {
		
		if (arduinoService != null) 
			arduinoService.desconectar();
		
		telas.dispose();
		System.exit(0);
	}
	
	public enum EstadoTotem {
		INICIO,
		DEPARTAMENTO,
		PERGUNTAS,
		CONFIRMACAO,
		FINAL
	}
}
