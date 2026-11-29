package br.edu.fatecgru.view;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import javax.swing.border.EmptyBorder;

import br.edu.fatecgru.model.Departamento;

public class PesquisaTelas extends JFrame {

	private static final long serialVersionUID = 1L;
	
	private CardLayout cardLayout;
	
	private JPanel contentPane;
	private JPanel cardIntroducao;
	private JPanel cardDepartamento;
	private JPanel cardPerguntas;
	private JPanel cardConfirmacao;
	private JPanel cardFinal;
	
	private JLabel lblIntroducao;
	private JLabel lblExplicacaoDepartamento;
	private JLabel lblIdDepartamento;
	private JLabel lblNomeDepartamento;
	private JLabel lblExplicacaoNota;
	private JLabel lblPergunta;
	private JLabel lblNota;
	private JLabel lblGrauResposta;
	private JLabel lblAnterior;
	private JLabel lblProximo;
	private JLabel lblConfirmacao;
	private JLabel lblFinal;
	
	private Timer timerErro;
	
	private String textoDepartamento;
	
	public PesquisaTelas() {
		setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		setBounds(100, 100, 655, 366);
		setMinimumSize(new Dimension(520, 360));
		setLocationRelativeTo(null);
		setExtendedState(JFrame.MAXIMIZED_BOTH);
		
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(20, 20, 20, 20));
		setContentPane(contentPane);
		
		cardLayout = new CardLayout(0, 0);
		contentPane.setLayout(cardLayout);
		
		cardIntroducao = new JPanel();
		cardDepartamento = new JPanel();
		cardPerguntas = new JPanel();
		cardConfirmacao = new JPanel();
		cardFinal = new JPanel();
		
		// Tela 1 (Introdução)
		contentPane.add(cardIntroducao, "TELA_INTRODUCAO");
		cardIntroducao.setLayout(new BorderLayout(10, 10));
		cardIntroducao.setBorder(new EmptyBorder(10, 10, 10, 10));
		
		lblIntroducao = new JLabel("<html><div style='text-align: center;'>"
				+ "<b>Seja bem vindo ao questionário de qualidade para departamentos</b><br><br>"
				+ "Pressione <b>qualquer</b> botão para começar"
				+ "</div></html>");
		lblIntroducao.setHorizontalAlignment(SwingConstants.CENTER);
		cardIntroducao.add(lblIntroducao, BorderLayout.CENTER);
		
		// Tela 2 (Seleção de departamento)
		contentPane.add(cardDepartamento, "TELA_DEPARTAMENTO");
		cardDepartamento.setLayout(new BorderLayout(10, 10));
		
		lblExplicacaoDepartamento = new JLabel("<html><div style='text-align: center;'><b>Digite o ID do seu departamento em termos de dois dígitos (Ex.: 01)</b><br><br>← - Apagar &nbsp;&nbsp;|&nbsp;&nbsp; → - Avançar</div></html>");
		lblExplicacaoDepartamento.setHorizontalAlignment(SwingConstants.CENTER);
		cardDepartamento.add(lblExplicacaoDepartamento, BorderLayout.NORTH);
		
		JPanel painelCentroDep = new JPanel(new GridBagLayout());
		GridBagConstraints gbcDep = new GridBagConstraints();
		gbcDep.gridx = 0;
		gbcDep.insets = new Insets(10, 10, 10, 10);
		
		lblIdDepartamento = new JLabel(" ");
		lblIdDepartamento.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblIdDepartamento.setHorizontalAlignment(SwingConstants.CENTER);
		gbcDep.gridy = 0;
		painelCentroDep.add(lblIdDepartamento, gbcDep);
		
		lblNomeDepartamento = new JLabel("<html>&nbsp;</html>");
		lblNomeDepartamento.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblNomeDepartamento.setHorizontalAlignment(SwingConstants.CENTER);
		gbcDep.gridy = 1;
		painelCentroDep.add(lblNomeDepartamento, gbcDep);
		
		cardDepartamento.add(painelCentroDep, BorderLayout.CENTER);
				
		// Tela 3 (Perguntas)
		contentPane.add(cardPerguntas, "TELA_PERGUNTA");
		cardPerguntas.setBorder(new EmptyBorder(10, 10, 10, 10));
		cardPerguntas.setLayout(new BorderLayout(20, 20));
		
		lblExplicacaoNota = new JLabel("<html><div style='text-align: center;'><b>Digite um valor de 1 a 9 como resposta.</b></div></html>");
		lblExplicacaoNota.setHorizontalAlignment(SwingConstants.CENTER);
		cardPerguntas.add(lblExplicacaoNota, BorderLayout.NORTH);
		
		lblAnterior = new JLabel("<html><div style='text-align: center;'>Anterior</div></html>");
		lblAnterior.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblAnterior.setHorizontalAlignment(SwingConstants.CENTER);
		lblAnterior.setPreferredSize(new Dimension(160, 0));
		cardPerguntas.add(lblAnterior, BorderLayout.WEST);
		
		lblProximo = new JLabel("<html><div style='text-align: center;'>Próximo</div></html>");
		lblProximo.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblProximo.setHorizontalAlignment(SwingConstants.CENTER);
		lblProximo.setPreferredSize(new Dimension(160, 0));
		cardPerguntas.add(lblProximo, BorderLayout.EAST);
		
		JPanel painelCentroPergunta = new JPanel(new GridBagLayout());
		GridBagConstraints gbcPerg = new GridBagConstraints();
		gbcPerg.gridx = 0;
		gbcPerg.insets = new Insets(10, 20, 10, 20);
		
		lblPergunta = new JLabel("Pergunta");
		lblPergunta.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblPergunta.setHorizontalAlignment(SwingConstants.CENTER);
		gbcPerg.gridy = 0;
		painelCentroPergunta.add(lblPergunta, gbcPerg);
		
		lblNota = new JLabel(" ");
		lblNota.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNota.setHorizontalAlignment(SwingConstants.CENTER);
		gbcPerg.gridy = 1;
		painelCentroPergunta.add(lblNota, gbcPerg);
		
		lblGrauResposta = new JLabel(" ");
		lblGrauResposta.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblGrauResposta.setHorizontalAlignment(SwingConstants.CENTER);
		gbcPerg.gridy = 2;
		painelCentroPergunta.add(lblGrauResposta, gbcPerg);
		
		cardPerguntas.add(painelCentroPergunta, BorderLayout.CENTER);
		
		// Tela 4 (Confirmação)
		contentPane.add(cardConfirmacao, "TELA_CONFIRMACAO");
		cardConfirmacao.setLayout(new BorderLayout(0, 0));
		cardConfirmacao.setBorder(new EmptyBorder(10, 10, 10, 10));
		
		lblConfirmacao = new JLabel("<html><div style='text-align: center;'><b>Tem certeza que quer enviar suas respostas?</b><br><br>← - Voltar para a última pergunta<br>→ - Confirmar e finalizar</div></html>");
		lblConfirmacao.setHorizontalAlignment(SwingConstants.CENTER);
		cardConfirmacao.add(lblConfirmacao);
		
		// Tela 5 (Tela Final)
		contentPane.add(cardFinal, "TELA_5");
		cardFinal.setLayout(new BorderLayout(0, 0));
		cardFinal.setBorder(new EmptyBorder(10, 10, 10, 10));
		
		lblFinal = new JLabel("<html><div style='text-align: center;'><b>Obrigado por responder!</b></div></html>");
		lblFinal.setHorizontalAlignment(SwingConstants.CENTER);
		cardFinal.add(lblFinal);
		
		this.addComponentListener(new ComponentAdapter() {
			@Override
			public void componentResized(ComponentEvent e) {
				redimensionarFontes();
			}
		});
		
		redimensionarFontes();
	}
	
	private void travarTamanho(JLabel label, int largura, int altura) {
		Dimension dim = new Dimension(largura, altura);
		label.setPreferredSize(dim);
		label.setMinimumSize(dim);
		label.setMaximumSize(dim);
	}
	
	private void redimensionarFontes() {
		int largura = getWidth();
		int altura = getHeight();
		
		int base = Math.min(largura / 35, altura / 20);
		if (base < 14) base = 14;
		
		Font fonteTitulo = new Font("Tahoma", Font.BOLD, (int) (base * 1.4));
		Font fonteNormal = new Font("Tahoma", Font.PLAIN, base);
		Font fonteDestaque = new Font("Tahoma", Font.BOLD, (int) (base * 1.8));
		Font fonteLateral = new Font("Tahoma", Font.PLAIN, (int) (base * 0.75));
		
		lblIntroducao.setFont(fonteNormal);
		lblExplicacaoDepartamento.setFont(fonteNormal);
		lblIdDepartamento.setFont(fonteDestaque);
		lblNomeDepartamento.setFont(fonteNormal);
		
		lblExplicacaoNota.setFont(fonteNormal);
		lblPergunta.setFont(fonteNormal);
		lblNota.setFont(fonteDestaque);
		lblGrauResposta.setFont(fonteNormal);
		
		lblAnterior.setFont(fonteLateral);
		lblProximo.setFont(fonteLateral);
		
		lblConfirmacao.setFont(fonteNormal);
		lblFinal.setFont(fonteTitulo);
		
		int larguraLateral = Math.max(90, largura / 6);
		lblAnterior.setPreferredSize(new Dimension(larguraLateral, 0));
		lblProximo.setPreferredSize(new Dimension(larguraLateral, 0));

		int larguraCentral = Math.max(50, largura - (larguraLateral * 2) - 100);
		int alturaLinhaNormal = (int) (base * 2.5);
		int alturaLinhaDestaque = (int) (base * 3.0);
		int alturaCaixaPergunta = (int) (base * 7.0);
		
		travarTamanho(lblIdDepartamento, larguraCentral, alturaLinhaDestaque);
		travarTamanho(lblNomeDepartamento, larguraCentral, alturaLinhaNormal);
		
		travarTamanho(lblPergunta, larguraCentral, alturaCaixaPergunta);
		travarTamanho(lblNota, larguraCentral, alturaLinhaDestaque);
		travarTamanho(lblGrauResposta, larguraCentral, alturaLinhaNormal);
		
		revalidate();
		repaint();
	}
	
	private void atualizarTela(Runnable acao) {
		if (SwingUtilities.isEventDispatchThread()) {
			acao.run();
		} else {
			SwingUtilities.invokeLater(acao);
		}
	}
	
	public void avancarTela() {
		atualizarTela(() -> cardLayout.next(contentPane));
	}
	
	public void voltarTela() {
		atualizarTela(() -> cardLayout.previous(contentPane));
	}
	
	public void voltarProInicio() {
		atualizarTela(() -> {
			Timer timer = new Timer(5000, e -> {
				reiniciarCampos();
				cardLayout.first(contentPane);
			});
			timer.setRepeats(false);
			timer.start();
		});
	}
	
	private void exibirMensagemTemporaria(JLabel label, String mensagemHtml, String textoAnterior) {
	    if (timerErro != null && timerErro.isRunning()) {
	        timerErro.stop(); 
	    }
	    
	    label.setText(mensagemHtml);
	    
	    timerErro = new Timer(2000, e -> label.setText(textoAnterior));
	    timerErro.setRepeats(false);
	    timerErro.start();
	}
	
	public void mostrarIdDepartamento(String id) {
	    atualizarTela(() -> {
	        if (timerErro != null && timerErro.isRunning()) {
	            timerErro.stop(); 
	        }
	        lblIdDepartamento.setText(id == null || id.isEmpty() ? " " : id);
	    });
	}

	public void mostrarDepartamento(Departamento dep) {
	    atualizarTela(() -> {
	        if (timerErro != null && timerErro.isRunning()) {
	            timerErro.stop(); 
	        }
	        
	        if (dep != null)
	        	textoDepartamento = "<html><div style='text-align: center;'><b>" + dep.getId() + " - " + dep.getNomeDepartamento() + "</b></div></html>";
	        else textoDepartamento = " ";
	        
	        lblNomeDepartamento.setText(textoDepartamento);
	    });	
	}
	
	public void mostrarErroDepartamento(String mensagem) {
	    atualizarTela(() -> {
	        exibirMensagemTemporaria(lblNomeDepartamento, "<html><div style='text-align: center; color: red;'><b>" + mensagem + "</b></div></html>", textoDepartamento);
	    });
	}
	
	public void mostrarTelaPergunta(int indicePerguntaAtual, String textoPergunta, int qtdPerguntas) {
		atualizarTela(() -> {
			if (indicePerguntaAtual < 1) {
				lblAnterior.setText("<html><div style='text-align: center;'>← Tela de Departamentos</div></html>");
			} else {
				lblAnterior.setText("<html><div style='text-align: center;'>← Pergunta Anterior</div></html>");
			}
			
			if (indicePerguntaAtual >= qtdPerguntas - 1) {
				lblProximo.setText("<html><div style='text-align: center;'>Tela de Confirmação →</div></html>");
			} else {
				lblProximo.setText("<html><div style='text-align: center;'>Próxima Pergunta →</div></html>");
			}
			
			lblPergunta.setText("<html><div style='text-align: center;'>"
					+ "<b>Pergunta " + (indicePerguntaAtual + 1) + " de " + qtdPerguntas + "</b><br><br>"
					+ textoPergunta
					+ "</div></html>");
		});
	}
	
	public void mostrarNotaResposta(String nota) {
		atualizarTela(() -> {
	        if (timerErro != null && timerErro.isRunning()) {
	            timerErro.stop(); 
	        }
	        
	        lblNota.setText(nota == null || nota.isEmpty() ? " " : nota);
	    });
	}
	
	public void mostrarGrauResposta(String grau) {
		atualizarTela(() -> {
	        if (timerErro != null && timerErro.isRunning()) {
	            timerErro.stop(); 
	        }
	        
	        lblGrauResposta.setText(grau == null || grau.isEmpty() ? " " : grau);
	    });
	}
	
	public void mostrarErroResposta(String msg) {
	    atualizarTela(() -> {
	        exibirMensagemTemporaria(lblGrauResposta, "<html><div style='text-align: center; color: red;'><b>" + msg + "</b></div></html>", " ");
	    });
	}
	
	private void reiniciarCampos() {
		lblIdDepartamento.setText(" ");
		textoDepartamento = " ";
		lblNomeDepartamento.setText(" ");
		lblNota.setText(" ");
		lblGrauResposta.setText(" ");
	}
	
	public void aoFecharJanela(Runnable acao) {
		this.addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
				acao.run();
			}
		});
	}
	
	
}