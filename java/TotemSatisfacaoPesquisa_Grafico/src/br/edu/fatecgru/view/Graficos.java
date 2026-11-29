package br.edu.fatecgru.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.RenderingHints;
import java.awt.geom.RoundRectangle2D;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.axis.CategoryAxis;
import org.jfree.chart.axis.NumberAxis;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.renderer.category.BarRenderer;
import org.jfree.chart.renderer.category.StandardBarPainter;
import org.jfree.data.category.DefaultCategoryDataset;

import com.formdev.flatlaf.FlatLightLaf;

import br.edu.fatecgru.controller.FeedbackController;
import br.edu.fatecgru.model.FeedbackDepartamento;

import javax.swing.JButton;
import javax.swing.JOptionPane;

import javax.swing.SwingWorker;

public class Graficos extends JFrame {

    private static final long serialVersionUID = 1L;

    // Paleta de cores.
    private static final Color AZUL_GELO = new Color(234, 246, 255);
    private static final Color AZUL_BEBE = new Color(213, 235, 255);
    private static final Color AZUL_CEU = new Color(145, 201, 245);
    private static final Color AZUL_TEXTO = new Color(52, 81, 107);
    private static final Color BRANCO = Color.WHITE;
    private static final Color BORDA = new Color(205, 228, 248);

    private final JTabbedPane abasGraficos = new JTabbedPane();
    private final JButton botaoAtualizar = new JButton();
    private final FeedbackController controller;

    public Graficos(
            List<FeedbackDepartamento> departamentos,
            List<FeedbackDepartamento> perguntas,
            List<FeedbackDepartamento> totais) {
        this(new FeedbackController(), departamentos, perguntas, totais);
    }

    // Permite reutilizar o controller usado na carga inicial dos dados.
    public Graficos(
            FeedbackController controller,
            List<FeedbackDepartamento> departamentos,
            List<FeedbackDepartamento> perguntas,
            List<FeedbackDepartamento> totais) {

        this.controller = controller;

        setTitle("Painel de avaliações");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1150, 800);
        setMinimumSize(new Dimension(850, 600));
        setLocationRelativeTo(null);

        // Painel principal.
        JPanel conteudo = new JPanel(new BorderLayout(0, 15));
        conteudo.setBackground(AZUL_GELO);
        conteudo.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Cabeçalho com degradê discreto.
        JPanel cabecalho = new PainelGradiente();
        cabecalho.setLayout(new BorderLayout());
        cabecalho.setBorder(new EmptyBorder(18, 22, 18, 22));

        JLabel titulo = new JLabel("Painel de avaliações");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 25));
        titulo.setForeground(AZUL_TEXTO);

        JLabel subtitulo = new JLabel(
                "Acompanhe as avaliações por departamento");
        subtitulo.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitulo.setForeground(AZUL_TEXTO);

        JPanel textosCabecalho = new JPanel(new GridLayout(2, 1, 0, 5));
        textosCabecalho.setOpaque(false);
        textosCabecalho.add(titulo);
        textosCabecalho.add(subtitulo);

        cabecalho.add(textosCabecalho, BorderLayout.CENTER);

        // Botão de atualização em formato de ícone, sem texto ou dependência externa.
        botaoAtualizar.setIcon(new IconeAtualizar());
        botaoAtualizar.setToolTipText("Atualizar gráficos");
        botaoAtualizar.getAccessibleContext().setAccessibleName("Atualizar gráficos");
        botaoAtualizar.getAccessibleContext().setAccessibleDescription(
                "Busca os dados mais recentes e atualiza os gráficos.");
        botaoAtualizar.setPreferredSize(new Dimension(48, 48));
        botaoAtualizar.setMinimumSize(new Dimension(48, 48));
        botaoAtualizar.setMaximumSize(new Dimension(48, 48));
        botaoAtualizar.setBorderPainted(false);
        botaoAtualizar.setContentAreaFilled(false);
        botaoAtualizar.setFocusPainted(false);
        botaoAtualizar.setOpaque(false);
        botaoAtualizar.setRolloverEnabled(true);
        botaoAtualizar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        botaoAtualizar.addActionListener(e -> atualizarDados());
        cabecalho.add(botaoAtualizar, BorderLayout.EAST);

        // Abas dos departamentos.
        abasGraficos.setFont(new Font("SansSerif", Font.BOLD, 13));
        abasGraficos.setBackground(AZUL_GELO);

        conteudo.add(cabecalho, BorderLayout.NORTH);
        conteudo.add(abasGraficos, BorderLayout.CENTER);
        setContentPane(conteudo);

        atualizarGraficos(departamentos, perguntas, totais);
    }

    // Executa as consultas fora da Event Dispatch Thread para não congelar a janela.
    private void atualizarDados() {
        botaoAtualizar.setEnabled(false);

        SwingWorker<DadosGraficos, Void> worker =
                new SwingWorker<DadosGraficos, Void>() {

            @Override
            protected DadosGraficos doInBackground() throws Exception {
                List<FeedbackDepartamento> departamentos =
                        controller.obterListaDepartamentos();
                List<FeedbackDepartamento> perguntas =
                        controller.obterListaPerguntas();
                List<FeedbackDepartamento> totais =
                        controller.obterTotalPorPerguntaENota();

                // O Service retorna null quando alguma consulta falha.
                // Nesse caso, mantém os gráficos atuais e informa o erro.
                if (departamentos == null || perguntas == null || totais == null) {
                    throw new IllegalStateException(
                            "Uma das consultas ao banco de dados não retornou dados.");
                }

                return new DadosGraficos(departamentos, perguntas, totais);
            }

            @Override
            protected void done() {
                try {
                    DadosGraficos dados = get();
                    atualizarGraficos(
                            dados.departamentos, dados.perguntas, dados.totais);
                } catch (Exception e) {
                    e.printStackTrace();
                    JOptionPane.showMessageDialog(
                            Graficos.this,
                            "Não foi possível atualizar os gráficos.\n"
                                    + "Verifique a conexão com o banco de dados.",
                            "Erro ao atualizar",
                            JOptionPane.ERROR_MESSAGE);
                } finally {
                    botaoAtualizar.setEnabled(true);
                }
            }
        };

        worker.execute();
    }

    private static class DadosGraficos {
        final List<FeedbackDepartamento> departamentos;
        final List<FeedbackDepartamento> perguntas;
        final List<FeedbackDepartamento> totais;

        DadosGraficos(
                List<FeedbackDepartamento> departamentos,
                List<FeedbackDepartamento> perguntas,
                List<FeedbackDepartamento> totais) {
            this.departamentos = departamentos;
            this.perguntas = perguntas;
            this.totais = totais;
        }
    }

    private void atualizarGraficos(
            List<FeedbackDepartamento> departamentos,
            List<FeedbackDepartamento> perguntas,
            List<FeedbackDepartamento> totais) {

        String abaSelecionada = null;
        if (abasGraficos.getSelectedIndex() >= 0) {
            abaSelecionada = abasGraficos.getTitleAt(
                    abasGraficos.getSelectedIndex());
        }
        abasGraficos.removeAll();

        // Proteção contra listas nulas.
        if (departamentos == null) {
            departamentos = Collections.emptyList();
        }
        if (perguntas == null) {
            perguntas = Collections.emptyList();
        }
        if (totais == null) {
            totais = Collections.emptyList();
        }

        // Relaciona os IDs das perguntas aos seus nomes.
        Map<Integer, String> nomesPerguntas = new HashMap<>();
        for (FeedbackDepartamento pergunta : perguntas) {
            nomesPerguntas.put(
                    pergunta.getIdPergunta(),
                    pergunta.getNomePergunta());
        }

        // O índice -1 representa a aba geral, que soma todos os departamentos.
        // Os demais índices representam os departamentos individualmente.
        for (int indiceDepartamento = -1;
                indiceDepartamento < departamentos.size();
                indiceDepartamento++) {

            boolean abaGeral = indiceDepartamento == -1;
            FeedbackDepartamento departamento = abaGeral
                    ? null : departamentos.get(indiceDepartamento);

            int idDepartamento = abaGeral
                    ? -1 : departamento.getIdDepartamento();
            String nomeDepartamento = abaGeral
                    ? "Respostas gerais"
                    : departamento.getNomeDerpartamento();

            // Grade de gráficos.
            JPanel grade = new JPanel(new GridLayout(0, 2, 15, 15));
            grade.setBackground(AZUL_GELO);
            grade.setBorder(new EmptyBorder(15, 15, 15, 15));

            if (perguntas.isEmpty()) {
                grade.setLayout(new BorderLayout());
                grade.add(criarMensagemVazia(
                        "Nenhuma pergunta cadastrada para exibição."));
            } else {
                // Percorre cada pergunta.
                for (FeedbackDepartamento pergunta : perguntas) {

                    int idPergunta = pergunta.getIdPergunta();
                    String nomePergunta = nomesPerguntas.get(idPergunta);

                    // Dataset.
                    DefaultCategoryDataset dataset =
                            new DefaultCategoryDataset();

                    // Inicializa as notas de 1 a 9 com zero.
                    for (int nota = 1; nota <= 9; nota++) {
                        dataset.addValue(
                                0,
                                "Respostas",
                                String.valueOf(nota));
                    }

                    // Busca os totais do departamento e da pergunta.
                    int totalRespostas = 0;

                    for (FeedbackDepartamento item : totais) {
                        if ((abaGeral
                                || item.getIdDepartamento() == idDepartamento)
                                && item.getIdPergunta() == idPergunta) {

                            int nota = item.getNota();
                            int quantidade = item.getTotalPergunta();

                            if (nota >= 1 && nota <= 9) {
                                String categoria = String.valueOf(nota);
                                Number atual = dataset.getValue(
                                        "Respostas", categoria);

                                dataset.addValue(
                                        atual.intValue() + quantidade,
                                        "Respostas",
                                        categoria);

                                totalRespostas += quantidade;
                            }
                        }
                    }

                    // Cartão e título da pergunta.
                    PainelCartao cartao = new PainelCartao();
                    cartao.setLayout(new BorderLayout(8, 12));

                    JLabel texto = new JLabel(
                            "<html><div style='width:340px'>"
                                    + (nomePergunta == null
                                            ? "Pergunta sem título"
                                            : nomePergunta)
                                    + "</div></html>");
                    texto.setFont(new Font("SansSerif", Font.BOLD, 14));
                    texto.setForeground(AZUL_TEXTO);
                    texto.setBorder(new EmptyBorder(0, 2, 5, 2));

                    cartao.add(texto, BorderLayout.NORTH);

                    if (totalRespostas == 0) {
                        JPanel vazio = new JPanel(new BorderLayout());
                        vazio.setOpaque(false);

                        JLabel mensagem = new JLabel(
                                "<html><div style='text-align:center'>"
                                        + "Ainda não existem avaliações "
                                        + "registradas para esta pergunta."
                                        + "</div></html>",
                                JLabel.CENTER);
                        mensagem.setFont(
                                new Font("SansSerif", Font.PLAIN, 13));
                        mensagem.setForeground(AZUL_TEXTO);
                        vazio.add(mensagem, BorderLayout.CENTER);
                        vazio.setPreferredSize(new Dimension(340, 220));

                        cartao.add(vazio, BorderLayout.CENTER);
                    } else {
                        JFreeChart chart = ChartFactory.createBarChart(
                                "",
                                "Nota",
                                "Número de respostas",
                                dataset,
                                PlotOrientation.VERTICAL,
                                false,
                                true,
                                false);

                        // Personalização do gráfico.
                        chart.setBackgroundPaint(BRANCO);
                        chart.setBorderVisible(false);

                        CategoryPlot plot = chart.getCategoryPlot();
                        plot.setBackgroundPaint(BRANCO);
                        plot.setOutlineVisible(false);
                        plot.setRangeGridlinePaint(BORDA);
                        plot.setRangeGridlinesVisible(true);
                        plot.setDomainGridlinesVisible(false);

                        // Personalização das barras.
                        BarRenderer renderer =
                                (BarRenderer) plot.getRenderer();
                        renderer.setSeriesPaint(0, AZUL_CEU);
                        renderer.setBarPainter(new StandardBarPainter());
                        renderer.setShadowVisible(false);
                        renderer.setDrawBarOutline(false);
                        renderer.setMaximumBarWidth(0.12);

                        // Eixo horizontal.
                        CategoryAxis eixoHorizontal =
                                plot.getDomainAxis();
                        eixoHorizontal.setLabelFont(
                                new Font("SansSerif", Font.BOLD, 12));
                        eixoHorizontal.setTickLabelFont(
                                new Font("SansSerif", Font.PLAIN, 11));
                        eixoHorizontal.setLabelPaint(AZUL_TEXTO);
                        eixoHorizontal.setTickLabelPaint(AZUL_TEXTO);

                        // Eixo vertical.
                        NumberAxis eixoVertical =
                                (NumberAxis) plot.getRangeAxis();
                        eixoVertical.setStandardTickUnits(
                                NumberAxis.createIntegerTickUnits());
                        eixoVertical.setLabelFont(
                                new Font("SansSerif", Font.BOLD, 12));
                        eixoVertical.setTickLabelFont(
                                new Font("SansSerif", Font.PLAIN, 11));
                        eixoVertical.setLabelPaint(AZUL_TEXTO);
                        eixoVertical.setTickLabelPaint(AZUL_TEXTO);

                        ChartPanel painelGrafico = new ChartPanel(chart);
                        painelGrafico.setPreferredSize(
                                new Dimension(340, 245));
                        painelGrafico.setBackground(BRANCO);
                        painelGrafico.setBorder(
                                BorderFactory.createEmptyBorder());

                        cartao.add(painelGrafico, BorderLayout.CENTER);
                    }

                    grade.add(cartao);
                }
            }

            // Área de rolagem do departamento.
            JScrollPane rolagem = new JScrollPane(grade);
            rolagem.setBorder(BorderFactory.createEmptyBorder());
            rolagem.getViewport().setBackground(AZUL_GELO);
            rolagem.getVerticalScrollBar().setUnitIncrement(16);
            rolagem.getHorizontalScrollBar().setUnitIncrement(16);

            // Cria a aba geral ou a aba do departamento.
            abasGraficos.addTab(
                    nomeDepartamento == null ? "Departamento" : nomeDepartamento,
                    rolagem);
        }

        // Restaura a aba selecionada antes da atualização, se ela ainda existir.
        if (abaSelecionada != null) {
            for (int i = 0; i < abasGraficos.getTabCount(); i++) {
                if (abaSelecionada.equals(abasGraficos.getTitleAt(i))) {
                    abasGraficos.setSelectedIndex(i);
                    break;
                }
            }
        }
    }

    private JPanel criarMensagemVazia(String mensagem) {
        JPanel painel = new JPanel(new BorderLayout());
        painel.setBackground(AZUL_GELO);

        JLabel texto = new JLabel(mensagem, JLabel.CENTER);
        texto.setFont(new Font("SansSerif", Font.PLAIN, 14));
        texto.setForeground(AZUL_TEXTO);

        painel.add(texto, BorderLayout.CENTER);
        return painel;
    }


    // Ícone vetorial delicado: botão arredondado azul-claro com seta de atualização.
    // Desenhado em Java para manter o projeto independente de arquivos de imagem.
    private static class IconeAtualizar implements javax.swing.Icon {

        @Override
        public int getIconWidth() {
            return 48;
        }

        @Override
        public int getIconHeight() {
            return 48;
        }

        @Override
        public void paintIcon(java.awt.Component componente, Graphics g,
                int x, int y) {

            Graphics2D g2 = (Graphics2D) g.create();
            g2.translate(x, y);
            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(
                    RenderingHints.KEY_STROKE_CONTROL,
                    RenderingHints.VALUE_STROKE_PURE);

            javax.swing.AbstractButton botao =
                    componente instanceof javax.swing.AbstractButton
                            ? (javax.swing.AbstractButton) componente : null;
            boolean desabilitado = botao != null && !botao.isEnabled();
            boolean hover = botao != null && botao.getModel().isRollover();

            Color fundo = desabilitado
                    ? new Color(239, 247, 253)
                    : hover ? new Color(222, 240, 255) : Color.WHITE;
            Color contorno = desabilitado
                    ? new Color(222, 235, 246) : BORDA;
            Color seta = desabilitado
                    ? new Color(158, 185, 207) : AZUL_CEU;

            // Sombra suave e pequena moldura arredondada.
            g2.setColor(new Color(52, 81, 107, desabilitado ? 5 : 13));
            g2.fill(new RoundRectangle2D.Float(5, 6, 39, 39, 15, 15));
            g2.setColor(fundo);
            g2.fill(new RoundRectangle2D.Float(4, 4, 39, 39, 14, 14));
            g2.setColor(contorno);
            g2.setStroke(new java.awt.BasicStroke(1.1f));
            g2.draw(new RoundRectangle2D.Float(4.5f, 4.5f, 38, 38, 14, 14));

            // Seta circular de atualização.
            g2.setColor(seta);
            g2.setStroke(new java.awt.BasicStroke(
                    2.8f, java.awt.BasicStroke.CAP_ROUND,
                    java.awt.BasicStroke.JOIN_ROUND));
            g2.draw(new java.awt.geom.Arc2D.Float(
                    13.5f, 13.5f, 20f, 20f, 42f, 276f,
                    java.awt.geom.Arc2D.OPEN));

            java.awt.geom.Path2D ponta = new java.awt.geom.Path2D.Float();
            ponta.moveTo(31.8, 12.7);
            ponta.lineTo(32.0, 19.0);
            ponta.lineTo(25.8, 17.2);
            ponta.closePath();
            g2.fill(ponta);

        }
    }

    // Cabeçalho com degradê horizontal suave.
    private static class PainelGradiente extends JPanel {

        private static final long serialVersionUID = 1L;

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            GradientPaint gradiente = new GradientPaint(
                    0, 0, AZUL_GELO,
                    getWidth(), getHeight(), AZUL_BEBE);

            g2.setPaint(gradiente);

            g2.fillRoundRect(
                    0, 0, getWidth(), getHeight(), 18, 18);

            g2.dispose();
        }

        @Override
        public boolean isOpaque() {
            return false;
        }
    }

    // Cartão branco com cantos arredondados e borda discreta.
    private static class PainelCartao extends JPanel {

        private static final long serialVersionUID = 1L;

        PainelCartao() {
            setOpaque(false);
            setBorder(new EmptyBorder(15, 15, 15, 15));
        }

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            // Sombra muito discreta.
            g2.setColor(new Color(52, 81, 107, 15));

            g2.fill(new RoundRectangle2D.Float(
                    2, 3, getWidth() - 4, getHeight() - 4, 18, 18));

            // Fundo e contorno do cartão.
            g2.setColor(BRANCO);

            g2.fill(new RoundRectangle2D.Float(
                    0, 0, getWidth() - 3, getHeight() - 4, 18, 18));

            g2.setColor(BORDA);

            g2.draw(new RoundRectangle2D.Float(
                    0.5f, 0.5f,
                    getWidth() - 4, getHeight() - 5,
                    18, 18));

            g2.dispose();
        }
    }

    public static void main(String[] args) {

        // Instala o FlatLaf antes de criar componentes Swing.
        FlatLightLaf.setup();

        // Personalização global da interface.
        UIManager.put("Panel.background", AZUL_GELO);
        UIManager.put("TabbedPane.background", AZUL_GELO);
        UIManager.put("TabbedPane.selectedBackground", BRANCO);
        UIManager.put("TabbedPane.foreground", AZUL_TEXTO);
        UIManager.put("TabbedPane.selectedForeground", AZUL_TEXTO);
        UIManager.put("TabbedPane.underlineColor", AZUL_CEU);
        UIManager.put("TabbedPane.showTabSeparators", false);
        UIManager.put("Component.arc", 12);

        try {
            FeedbackController controller = new FeedbackController();

            // Busca os dados através do controller.
            List<FeedbackDepartamento> departamentos =
                    controller.obterListaDepartamentos();

            List<FeedbackDepartamento> perguntas =
                    controller.obterListaPerguntas();

            List<FeedbackDepartamento> totais =
                    controller.obterTotalPorPerguntaENota();

            // Cria a interface na Event Dispatch Thread.
            SwingUtilities.invokeLater(() -> {
                Graficos frame = new Graficos(
                        controller,
                        departamentos,
                        perguntas,
                        totais);
                frame.setVisible(true);
            });

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
