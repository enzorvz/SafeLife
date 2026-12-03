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
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class HomeCliente extends JPanel {

    // Índices das colunas (evita usar números soltos no código)
    private static final int COL_CODIGO = 0;
    private static final int COL_CLIENTE = 1;
    private static final int COL_SETOR = 2;
    private static final int COL_CONTATO = 3;
    private static final int COL_CADASTRO = 4;
    private static final int COL_ACOES = 5;

    private static final String[] COLUNAS = {
            "Código", "Cliente", "Setor", "Contato", "Cadastro", "Ações"
    };

    private static final String TODOS = "Todos os setores";
    private static final DateTimeFormatter DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private final TelaBase app;
    private final DefaultTableModel model;
    private final JTable tabela;
    private final TableRowSorter<DefaultTableModel> sorter;
    private final JTextField busca;
    private final JComboBox<String> cbSetor;

    public HomeCliente(TelaBase app) {
        this.app = app;

        setLayout(new BorderLayout());
        setBackground(app.FUNDO);
        setBorder(BorderFactory.createEmptyBorder(25, 28, 24, 28));

        // ===== Modelo (os dados da tabela) =====
        // A data é um LocalDate de verdade, assim a ordenação respeita o calendário
        // (como texto, "12/08" ficaria depois de "03/09")
        model = new DefaultTableModel(COLUNAS, 0) {
            @Override
            public boolean isCellEditable(int linha, int coluna) {
                return false;
            }

            @Override
            public Class<?> getColumnClass(int coluna) {
                if (coluna == COL_CADASTRO) return LocalDate.class;
                return String.class;
            }
        };

        adicionarCliente("CLI-0001", "ProtecMax Ltda", "Indústria",
                "(11) 4002-8922", LocalDate.of(2026, 8, 12));
        adicionarCliente("CLI-0002", "Construtora Alfa", "Construção Civil",
                "(11) 3355-1120", LocalDate.of(2026, 9, 3));
        adicionarCliente("CLI-0003", "Metalúrgica Sul", "Indústria",
                "(11) 2988-4471", LocalDate.of(2026, 9, 15));
        adicionarCliente("CLI-0004", "Obras & Cia", "Construção Civil",
                "(11) 4433-2200", LocalDate.of(2026, 9, 18));
        adicionarCliente("CLI-0005", "Vitória Segurança EPI", "Distribuidor",
                "(11) 5511-9080", LocalDate.of(2026, 9, 19));

        // ===== Tabela =====
        tabela = criarTabela();
        sorter = new TableRowSorter<>(model);
        tabela.setRowSorter(sorter);

        // ===== Topo: título + botão de novo cliente =====
        JPanel topo = new JPanel(new BorderLayout());
        topo.setOpaque(false);
        topo.add(app.titulo("Clientes", "64 clientes cadastrados"), BorderLayout.WEST);

        JButton novo = app.vermelho("+ Novo Cliente");
        novo.addActionListener(e -> abrirFormulario(-1));
        topo.add(novo, BorderLayout.EAST);
        add(topo, BorderLayout.NORTH);

        // ===== Filtros: busca + setor =====
        busca = app.campo("Buscar por nome ou código...");
        busca.getDocument().addDocumentListener(new AoDigitar(this::aplicarFiltros));

        cbSetor = new JComboBox<>(new String[]{
                TODOS, "Indústria", "Construção Civil", "Distribuidor"
        });
        cbSetor.setBackground(app.PAINEL);
        cbSetor.setForeground(app.TEXTO);
        cbSetor.addActionListener(e -> aplicarFiltros());

        JPanel filtros = new JPanel(new BorderLayout(10, 0));
        filtros.setOpaque(false);
        filtros.add(busca, BorderLayout.CENTER);
        filtros.add(cbSetor, BorderLayout.EAST);

        // ===== Centro: filtros em cima, tabela embaixo =====
        JPanel centro = new JPanel(new BorderLayout(0, 12));
        centro.setOpaque(false);
        centro.add(filtros, BorderLayout.NORTH);
        centro.add(criarPainelTabela(), BorderLayout.CENTER);
        add(centro, BorderLayout.CENTER);
    }

    // ================= DADOS =================

    private void adicionarCliente(String codigo, String nome, String setor,
                                  String contato, LocalDate cadastro) {
        model.addRow(new Object[]{codigo, nome, setor, contato, cadastro, "Editar"});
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

        // Data exibida no formato dd/MM/yyyy
        t.getColumnModel().getColumn(COL_CADASTRO).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            protected void setValue(Object valor) {
                setText(valor instanceof LocalDate
                        ? ((LocalDate) valor).format(DATA)
                        : String.valueOf(valor));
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

    // Junta busca + setor em um único filtro (um não apaga o outro)
    private void aplicarFiltros() {
        List<RowFilter<DefaultTableModel, Integer>> filtros = new ArrayList<>();

        // A busca olha só código e nome do cliente
        String texto = busca.getText().trim();
        if (!texto.isEmpty()) {
            filtros.add(RowFilter.regexFilter(
                    "(?i)" + Pattern.quote(texto), COL_CODIGO, COL_CLIENTE));
        }

        String setor = (String) cbSetor.getSelectedItem();
        if (setor != null && !setor.equals(TODOS)) {
            filtros.add(RowFilter.regexFilter(
                    "(?i)^" + Pattern.quote(setor) + "$", COL_SETOR));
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
        JTextField setor = new JTextField();
        JTextField contato = new JTextField();

        if (edicao) {
            nome.setText((String) model.getValueAt(linhaModelo, COL_CLIENTE));
            setor.setText((String) model.getValueAt(linhaModelo, COL_SETOR));
            contato.setText((String) model.getValueAt(linhaModelo, COL_CONTATO));
        }

        Object[] campos = {
                "Nome do cliente:", nome,
                "Setor:", setor,
                "Contato (com DDD):", contato
        };
        String titulo = edicao ? "Editar Cliente" : "Novo Cliente";

        // Repete até os dados serem válidos ou o usuário cancelar
        while (true) {
            int resposta = JOptionPane.showConfirmDialog(
                    app, campos, titulo, JOptionPane.OK_CANCEL_OPTION);
            if (resposta != JOptionPane.OK_OPTION) return;

            String n = nome.getText().trim();
            String s = setor.getText().trim();
            String c = contato.getText().trim();

            if (n.isEmpty() || s.isEmpty() || c.isEmpty()) {
                JOptionPane.showMessageDialog(app, "Preencha nome, setor e contato.");
                continue;
            }

            // Telefone com DDD tem 10 ou 11 dígitos
            int digitos = c.replaceAll("\\D", "").length();
            if (digitos < 10 || digitos > 11) {
                JOptionPane.showMessageDialog(app,
                        "Contato inválido. Informe o telefone com DDD.");
                continue;
            }

            if (edicao) {
                model.setValueAt(n, linhaModelo, COL_CLIENTE);
                model.setValueAt(s, linhaModelo, COL_SETOR);
                model.setValueAt(c, linhaModelo, COL_CONTATO);
            } else {
                // Cliente novo recebe a data de hoje (e não o texto "Hoje")
                adicionarCliente(String.format("CLI-%04d", model.getRowCount() + 1),
                        n, s, c, LocalDate.now());
            }

            garantirSetor(s);
            return;
        }
    }

    // Se o setor é novo, adiciona no filtro de setores
    private void garantirSetor(String setor) {
        for (int i = 0; i < cbSetor.getItemCount(); i++) {
            if (cbSetor.getItemAt(i).equalsIgnoreCase(setor)) return;
        }
        cbSetor.addItem(setor);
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
