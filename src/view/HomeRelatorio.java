package view;
import javax.swing.*;
import java.awt.*;

public class HomeRelatorio extends JPanel {



    // Cada relatório da tela é um item deste enum.
    // Assim não precisamos de "números mágicos" (1, 2, 3) para saber qual cartão é qual.
    private enum Relatorio {
        PRODUTOS("Produtos", "128 itens - 7 com estoque baixo", true, false),
        CLIENTES("Clientes", "64 cadastrados - 3 novos na semana", true, true),
        VENDAS("Vendas", "Em definição", false, false);

        final String nome;
        final String descricao;
        final boolean habilitado;
        final boolean contornado; // true = botão só com borda colorida

        Relatorio(String nome, String descricao, boolean habilitado, boolean contornado) {
            this.nome = nome;
            this.descricao = descricao;
            this.habilitado = habilitado;
            this.contornado = contornado;
        }
    }

    public HomeRelatorio(TelaBase app) {
        setLayout(new BorderLayout());
        setBackground(app.FUNDO);
        setBorder(BorderFactory.createEmptyBorder(25, 28, 24, 28));

        // Título da tela
        add(app.titulo("Relatórios", "Selecione o relatório que deseja visualizar"),
                BorderLayout.NORTH);

        // Painel com os 3 cartões lado a lado (1 linha, 3 colunas, 18px entre eles)
        JPanel cards = new JPanel(new GridLayout(1, 3, 18, 0));
        cards.setOpaque(false);
        cards.setBorder(BorderFactory.createEmptyBorder(18, 0, 0, 0));

        // Um cartão para cada item do enum
        for (Relatorio r : Relatorio.values()) {
            cards.add(criarCartao(app, r));
        }

        // Área principal: os cartões ficam no topo, sem esticar na vertical
        JPanel area = new JPanel(new BorderLayout());
        area.setOpaque(false);
        area.add(cards, BorderLayout.NORTH);

        add(area, BorderLayout.CENTER);
    }

    // Cor de cada relatório
    private Color corDe(TelaBase app, Relatorio r) {
        switch (r) {
            case PRODUTOS:
                return app.VERMELHO;
            case CLIENTES:
                return new Color(40, 180, 75);
            default:
                return new Color(125, 125, 125);
        }
    }

    // Monta um cartão completo
    private JPanel criarCartao(TelaBase app, Relatorio r) {
        Color cor = corDe(app, r);

        JPanel painel = app.card();
        painel.setLayout(new BoxLayout(painel, BoxLayout.Y_AXIS));
        painel.setBorder(BorderFactory.createEmptyBorder(16, 12, 16, 12));

        Icone icone = new Icone(cor, r);

        JLabel titulo = app.texto(r.nome, 14, app.TEXTO, true);
        JLabel subtitulo = app.texto(r.descricao, 11, app.CINZA, false);
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        subtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton botao = criarBotao(app, r, cor);
        botao.setAlignmentX(Component.CENTER_ALIGNMENT);
        botao.setMaximumSize(new Dimension(145, 34));

        // Ordem vertical dos componentes dentro do cartão
        painel.add(icone);
        painel.add(Box.createVerticalStrut(6));
        painel.add(titulo);
        painel.add(Box.createVerticalStrut(5));
        painel.add(subtitulo);
        painel.add(Box.createVerticalStrut(16));
        painel.add(botao);

        return painel;
    }

    // Cria o botão de acordo com o estado do relatório
    private JButton criarBotao(TelaBase app, Relatorio r, Color cor) {

        // Relatório ainda indisponível: botão cinza e desativado
        if (!r.habilitado) {
            JButton botao = app.neutro("Indisponível");
            botao.setEnabled(false);
            return botao;
        }

        JButton botao = app.vermelho("Ver relatório");

        // Estilo "contornado": fundo do painel, texto e borda na cor do relatório
        if (r.contornado) {
            botao.setBackground(app.PAINEL);
            botao.setForeground(cor);
            botao.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(cor),
                    BorderFactory.createEmptyBorder(8, 14, 8, 14)));
        }

        // Por enquanto só mostra uma mensagem (parte funcional vem depois)
        botao.addActionListener(e ->
                JOptionPane.showMessageDialog(
                        app, "Relatório de " + r.nome.toLowerCase() + "."));

        return botao;
    }

    // Ícone desenhado à mão: círculo externo + desenho interno de cada relatório
    private static class Icone extends JPanel {

        private final Color cor;
        private final Relatorio tipo;

        Icone(Color cor, Relatorio tipo) {
            this.cor = cor;
            this.tipo = tipo;

            setOpaque(false);
            setPreferredSize(new Dimension(40, 38));
            setMaximumSize(new Dimension(40, 38));
            setAlignmentX(Component.CENTER_ALIGNMENT);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            // Copia o Graphics para não alterar o original do Swing
            Graphics2D g2 = (Graphics2D) g.create();
            try {
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(cor);
                g2.setStroke(new BasicStroke(1.7f));

                // Centraliza o desenho de 30x30 dentro do painel
                int x = (getWidth() - 30) / 2;
                int y = (getHeight() - 30) / 2;

                g2.drawOval(x, y, 30, 30);

                switch (tipo) {
                    case PRODUTOS:
                        // Caixa: retângulo + linha da tampa + divisão central
                        g2.drawRect(x + 8, y + 9, 14, 13);
                        g2.drawLine(x + 8, y + 14, x + 22, y + 14);
                        g2.drawLine(x + 15, y + 9, x + 15, y + 14);
                        break;

                    case CLIENTES:
                        // Pessoa: cabeça (círculo) + ombros (meio arco)
                        g2.drawOval(x + 10, y + 6, 10, 10);
                        g2.drawArc(x + 6, y + 16, 18, 10, 0, 180);
                        break;

                    default:
                        // Vendas: linha de gráfico subindo
                        g2.drawLine(x + 6, y + 20, x + 13, y + 11);
                        g2.drawLine(x + 13, y + 11, x + 19, y + 16);
                        g2.drawLine(x + 19, y + 16, x + 25, y + 7);
                        break;
                }
            } finally {
                g2.dispose(); // sempre libera o Graphics, mesmo se der erro
            }
        }
    }
}
