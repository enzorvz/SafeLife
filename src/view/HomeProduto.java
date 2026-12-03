package view;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

public class HomeProduto extends JPanel {

    // Índices das colunas (evita usar números soltos no código)
    private static final int COL_CODIGO = 0;
    private static final int COL_PRODUTO = 1;
    private static final int COL_CATEGORIA = 2;
    private static final int COL_ESTOQUE = 3;
    private static final int COL_PRECO = 4;
    private static final int COL_STATUS = 5;
    private static final int COL_ACOES = 6;

    private static final String[] COLUNAS = {
            "Código", "Produto", "Categoria", "Estoque", "Preço", "Status", "Ações"
    };

    // Abaixo desta quantidade o produto é considerado "Baixo"
    private static final int LIMITE_ESTOQUE_BAIXO = 10;
    private static final String TODAS = "Todas";

    private static final Locale PT_BR = Locale.forLanguageTag("pt-BR");
    private static final NumberFormat MOEDA = NumberFormat.getCurrencyInstance(PT_BR);

    private final TelaBase app;
    private final DefaultTableModel model;
    private final JTable tabela;
    private final TableRowSorter<DefaultTableModel> sorter;
    private final JTextField busca;
    private final JComboBox<String> cbCategoria;
    private boolean apenasBaixo = false;

    public HomeProduto(TelaBase app) {
        this.app = app;

        setLayout(new BorderLayout());
        setBackground(app.FUNDO);
        setBorder(BorderFactory.createEmptyBorder(25, 28, 24, 28));

        // ===== Modelo (os dados da tabela) =====
        // Estoque e preço são números de verdade, assim a ordenação funciona (5 < 42)
        model = new DefaultTableModel(COLUNAS, 0) {
            @Override
            public boolean isCellEditable(int linha, int coluna) {
                return false;
            }

            @Override
            public Class<?> getColumnClass(int coluna) {
                if (coluna == COL_ESTOQUE) return Integer.class;
                if (coluna == COL_PRECO) return Double.class;
                return String.class;
            }
        };

        adicionarProduto("EPI-0001", "Capacete de Segurança", "EPIs", 42, 89.90);
        adicionarProduto("EPI-0002", "Luva de Proteção", "EPIs", 5, 34.90);
        adicionarProduto("EPI-0003", "Máscara Respiratória", "EPIs", 3, 59.90);
        adicionarProduto("EPI-0004", "Bota Antiderrapante", "EPIs", 28, 129.90);
        adicionarProduto("EPI-0005", "Óculos de Proteção", "EPIs", 8, 24.90);
        adicionarProduto("EPI-0006", "Protetor Auricular", "EPIs", 51, 14.90);

        // ===== Tabela =====
        tabela = criarTabela();
        sorter = new TableRowSorter<>(model);
        tabela.setRowSorter(sorter);

        // ===== Topo: título + botão de novo produto =====
        JPanel topo = new JPanel(new BorderLayout());
        topo.setOpaque(false);
        topo.add(app.titulo("Produtos", "128 produtos cadastrados - 7 com estoque baixo"),
                BorderLayout.WEST);

        JButton novo = app.vermelho("+ Novo Produto");
        novo.addActionListener(e -> abrirFormulario(-1));
        topo.add(novo, BorderLayout.EAST);
        add(topo, BorderLayout.NORTH);

        // ===== Filtros: busca + categoria + estoque baixo =====
        busca = app.campo("Buscar por nome ou código...");
        busca.getDocument().addDocumentListener(new AoDigitar(this::aplicarFiltros));

        cbCategoria = new JComboBox<>(new String[]{TODAS, "EPIs"});
        cbCategoria.setBackground(app.PAINEL);
        cbCategoria.setForeground(app.TEXTO);
        cbCategoria.addActionListener(e -> aplicarFiltros());

        JButton baixo = app.contorno("Estoque baixo");
        baixo.addActionListener(e -> {
            apenasBaixo = !apenasBaixo; // liga/desliga o filtro
            baixo.setText(apenasBaixo ? "Ver todos" : "Estoque baixo");
            aplicarFiltros();
        });

        JPanel direita = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        direita.setOpaque(false);
        direita.add(cbCategoria);
        direita.add(baixo);

        JPanel filtros = new JPanel(new BorderLayout(10, 0));
        filtros.setOpaque(false);
        filtros.add(busca, BorderLayout.CENTER);
        filtros.add(direita, BorderLayout.EAST);

        // ===== Centro: filtros em cima, tabela embaixo =====
        JPanel centro = new JPanel(new BorderLayout(0, 12));
        centro.setOpaque(false);
        centro.add(filtros, BorderLayout.NORTH);
        centro.add(criarPainelTabela(), BorderLayout.CENTER);
        add(centro, BorderLayout.CENTER);
    }

    // ================= DADOS =================

    // Adiciona uma linha; o status é calculado a partir do estoque
    private void adicionarProduto(String codigo, String nome, String categoria,
                                  int estoque, double preco) {
        model.addRow(new Object[]{
                codigo, nome, categoria, estoque, preco, statusDe(estoque), "Editar"
        });
    }

    private String statusDe(int estoque) {
        return estoque < LIMITE_ESTOQUE_BAIXO ? "● Baixo" : "● OK";
    }

    // ================= TABELA =================

    private JTable criarTabela() {
        JTable t = new JTable(model);
        t.setBackground(app.PAINEL);
        t.setForeground(app.TEXTO);
        t.setGridColor(new Color(43, 43, 43));
        t.setSelectionBackground(new Color(65, 35, 35));
        t.setSelectionForeground(Color.WHITE);
        t.setRowHeight(38);
        t.setFont(new Font("Arial", Font.PLAIN, 12));
        t.setFillsViewportHeight(true);
        t.setShowVerticalLines(false);

        JTableHeader cabecalho = t.getTableHeader();
        cabecalho.setBackground(new Color(28, 28, 28));
        cabecalho.setForeground(app.CINZA);
        cabecalho.setFont(new Font("Arial", Font.PLAIN, 11));
        cabecalho.setPreferredSize(new Dimension(0, 34));
        cabecalho.setReorderingAllowed(false);

        // Preço formatado como moeda (R$ 89,90)
        t.getColumnModel().getColumn(COL_PRECO).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            protected void setValue(Object valor) {
                setText(valor instanceof Number
                        ? MOEDA.format(((Number) valor).doubleValue())
                        : String.valueOf(valor));
            }
        });

        // Status colorido (vermelho = baixo, verde = ok)
        t.getColumnModel().getColumn(COL_STATUS).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable tb, Object valor,
                                                           boolean sel, boolean foco,
                                                           int linha, int coluna) {
                super.getTableCellRendererComponent(tb, valor, sel, foco, linha, coluna);
                if (!sel) {
                    boolean baixo = String.valueOf(valor).contains("Baixo");
                    setForeground(baixo ? app.VERMELHO : new Color(40, 180, 75));
                }
                return this;
            }
        });

        // "Editar" com cara de link
        t.getColumnModel().getColumn(COL_ACOES).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable tb, Object valor,
                                                           boolean sel, boolean foco,
                                                           int linha, int coluna) {
                super.getTableCellRendererComponent(tb, valor, sel, foco, linha, coluna);
                if (!sel) setForeground(app.VERMELHO);
                return this;
            }
        });

        // Clique na coluna "Ações" abre a edição.
        // A linha da tela muda quando filtra/ordena, então convertemos para a linha do modelo.
        t.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int linhaTela = t.rowAtPoint(e.getPoint());
                int colunaTela = t.columnAtPoint(e.getPoint());
                if (linhaTela < 0 || colunaTela < 0) return;

                if (t.convertColumnIndexToModel(colunaTela) == COL_ACOES) {
                    abrirFormulario(t.convertRowIndexToModel(linhaTela));
                }
            }
        });

        return t;
    }

    // Cartão que envolve a tabela com scroll
    private JPanel criarPainelTabela() {
        JPanel painel = app.card();
        painel.setLayout(new BorderLayout());
        painel.setBorder(BorderFactory.createEmptyBorder(7, 7, 7, 7));

        JScrollPane scroll = new JScrollPane(tabela);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(app.PAINEL);

        painel.add(scroll, BorderLayout.CENTER);
        return painel;
    }

    // ================= FILTROS =================

    // Junta busca + categoria + estoque baixo em um único filtro
    private void aplicarFiltros() {
        List<RowFilter<DefaultTableModel, Integer>> filtros = new ArrayList<>();

        // A busca olha só código e nome (não a coluna "Ações" ou "Status")
        String texto = busca.getText().trim();
        if (!texto.isEmpty()) {
            filtros.add(RowFilter.regexFilter(
                    "(?i)" + Pattern.quote(texto), COL_CODIGO, COL_PRODUTO));
        }

        String categoria = (String) cbCategoria.getSelectedItem();
        if (categoria != null && !categoria.equals(TODAS)) {
            filtros.add(RowFilter.regexFilter(
                    "(?i)^" + Pattern.quote(categoria) + "$", COL_CATEGORIA));
        }

        if (apenasBaixo) {
            filtros.add(RowFilter.numberFilter(
                    RowFilter.ComparisonType.BEFORE, LIMITE_ESTOQUE_BAIXO, COL_ESTOQUE));
        }

        if (filtros.isEmpty()) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(RowFilter.andFilter(filtros));
        }
    }

    // ================= FORMULÁRIO (novo / editar) =================

    // linhaModelo = -1 para cadastrar; senão, edita a linha informada
    private void abrirFormulario(int linhaModelo) {
        boolean edicao = linhaModelo >= 0;

        JTextField nome = new JTextField();
        JTextField categoria = new JTextField("EPIs");
        JTextField quantidade = new JTextField();
        JTextField preco = new JTextField();

        if (edicao) {
            nome.setText((String) model.getValueAt(linhaModelo, COL_PRODUTO));
            categoria.setText((String) model.getValueAt(linhaModelo, COL_CATEGORIA));
            quantidade.setText(String.valueOf(model.getValueAt(linhaModelo, COL_ESTOQUE)));
            double valor = (Double) model.getValueAt(linhaModelo, COL_PRECO);
            preco.setText(String.format(PT_BR, "%.2f", valor));
        }

        Object[] campos = {
                "Nome do produto:", nome,
                "Categoria:", categoria,
                "Quantidade:", quantidade,
                "Preço (ex: 89,90):", preco
        };
        String titulo = edicao ? "Editar Produto" : "Novo Produto";

        // Repete até os dados serem válidos ou o usuário cancelar
        while (true) {
            int resposta = JOptionPane.showConfirmDialog(
                    app, campos, titulo, JOptionPane.OK_CANCEL_OPTION);
            if (resposta != JOptionPane.OK_OPTION) return;

            String n = nome.getText().trim();
            String c = categoria.getText().trim();
            int qtd;
            double valor;

            try {
                qtd = Integer.parseInt(quantidade.getText().trim());
                valor = lerPreco(preco.getText());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(app, "Quantidade ou preço inválido.");
                continue;
            }

            if (n.isEmpty() || c.isEmpty() || qtd < 0 || !Double.isFinite(valor) || valor < 0) {
                JOptionPane.showMessageDialog(app,
                        "Preencha nome e categoria e informe valores positivos.");
                continue;
            }

            if (edicao) {
                model.setValueAt(n, linhaModelo, COL_PRODUTO);
                model.setValueAt(c, linhaModelo, COL_CATEGORIA);
                model.setValueAt(qtd, linhaModelo, COL_ESTOQUE);
                model.setValueAt(valor, linhaModelo, COL_PRECO);
                model.setValueAt(statusDe(qtd), linhaModelo, COL_STATUS);
            } else {
                adicionarProduto(String.format("EPI-%04d", model.getRowCount() + 1),
                        n, c, qtd, valor);
            }

            garantirCategoria(c);
            return;
        }
    }

    // Aceita "89,90", "89.90" e "R$ 1.234,56"
    private double lerPreco(String texto) {
        String limpo = texto.replace("R$", "").trim();
        if (limpo.contains(",")) {
            limpo = limpo.replace(".", "").replace(",", ".");
        }
        return Double.parseDouble(limpo);
    }

    // Se a categoria é nova, adiciona no filtro de categorias
    private void garantirCategoria(String categoria) {
        for (int i = 0; i < cbCategoria.getItemCount(); i++) {
            if (cbCategoria.getItemAt(i).equalsIgnoreCase(categoria)) return;
        }
        cbCategoria.addItem(categoria);
    }

    // Avisa a tela sempre que o texto da busca muda
    private static class AoDigitar implements DocumentListener {
        private final Runnable acao;

        AoDigitar(Runnable acao) {
            this.acao = acao;
        }

        @Override
        public void insertUpdate(DocumentEvent e) {
            acao.run();
        }

        @Override
        public void removeUpdate(DocumentEvent e) {
            acao.run();
        }

        @Override
        public void changedUpdate(DocumentEvent e) {
            acao.run();
        }
    }
}
