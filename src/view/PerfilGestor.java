package view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;


// fiz apenas a aparencia, deixei toda a func pra tu!!

public class PerfilGestor extends JFrame {

    // Paleta de cores
    private static final Color BG_MAIN   = new Color(0x0A0A0A);
    private static final Color BG_SIDE   = new Color(0x111111);
    private static final Color BG_CARD   = new Color(0x141414);
    private static final Color BORDER    = new Color(0x2A2A2A);
    private static final Color RED       = new Color(0xE5231B);
    private static final Color TEXT      = Color.WHITE;
    private static final Color MUTED     = new Color(0x8A8A8A);

    private static final Font F_TITLE = new Font("Bold1", Font.BOLD, 22);
    private static final Font F_BOLD  = new Font("Bold2", Font.BOLD, 15);
    private static final Font F_TEXT  = new Font("Plain1", Font.PLAIN, 14);
    private static final Font F_SMALL = new Font("Plain2", Font.PLAIN, 12);

    // arruma isso no CRUD depois enzinho
    private final TextoArredondado txtNome     = new TextoArredondado("Nome do Gestor");
    private final TextoArredondado txtEmail    = new TextoArredondado("gestor@exemplo.com");
    private final TextoArredondado txtTelefone = new TextoArredondado("(00) 00000-0000");
    private final TextoArredondado txtEndereco = new TextoArredondado("Rua, número, bairro");
    private final ButtonArredondado btnSalvar  = new ButtonArredondado("Salvar Alterações");

    public PerfilGestor() {
        super("Safe Life - Perfil");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1340, 1000);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(BG_SIDE);

        add(logo(), BorderLayout.NORTH);
        add(barralateral(), BorderLayout.WEST);
        add(informacoes(), BorderLayout.CENTER);
        add(Footer(), BorderLayout.SOUTH);
    }

    private JPanel logo() {
        Dimension d =  Toolkit.getDefaultToolkit().getScreenSize();
        JPanel header = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        header.setPreferredSize(new Dimension(d.width,50));
        header.setBackground(Color.BLACK);
        header.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER));

        ImageIcon iconOriginal = new ImageIcon("src/imagem/logo2.jpeg");
        Image imgRedimensionada = iconOriginal.getImage()
                .getScaledInstance(200, 220,1);


        JLabel logo = new JLabel(new ImageIcon(imgRedimensionada));

logo.setBorder(BorderFactory.createEmptyBorder(15,0,0,0));

logo.setPreferredSize(new Dimension(200,49));
        header.add(logo);
        return header;
    }


    private JPanel barralateral() {
        Dimension d =Toolkit.getDefaultToolkit().getScreenSize();
        JPanel painelesquerdo =new JPanel();
        painelesquerdo.setBackground(new Color(53, 53, 53));
        painelesquerdo.setPreferredSize(new Dimension(250,d.height));
        painelesquerdo.setLayout(new GridLayout(2,1));
        painelesquerdo.setBorder( BorderFactory.createMatteBorder( 0, 0, 0, 0,new Color(53, 53, 53)));
        JMenuBar painelesquerdosuperior =new JMenuBar();
        painelesquerdosuperior.setLayout(new GridLayout(7,1));

        painelesquerdosuperior.setBorder( BorderFactory.createMatteBorder( 0, 0, 0, 0, new Color(53, 53, 53)));

        painelesquerdosuperior.setBackground(new Color(53, 53, 53));
        JLabel inicio = new JLabel("Inicio");
        inicio.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getButton()==1){
                    new Home();
                    dispose();
                }
            }
        });

        inicio.setBorder(BorderFactory.createEmptyBorder(10,20,0,0));
        inicio.setForeground(new Color(255,255,255,255));

        JMenu produto = new JMenu("Produtos");
        produto.setBorder(BorderFactory.createEmptyBorder(10,20,0,0));
        produto.setForeground(new Color(255,255,255,255));

        JMenuItem cadastrar = new JMenuItem("Cadastrar");
        cadastrar.addActionListener(e->{
            new CadastroProduto();
            dispose();
        });
        produto.add(cadastrar);

        JMenuItem telasProdutos = new JMenuItem("Tela Produtos");
        telasProdutos.addActionListener(e->{
            TelaBase t = new TelaBase();
            t.homenproduto();
            dispose();
        });
        produto.add(telasProdutos);

        JMenuItem pedirResEstoque = new JMenuItem("Pedir re-estoque");
        pedirResEstoque.addActionListener(e->{
            new ReEstoque();
            dispose();
        });
        produto.add(pedirResEstoque);

        JLabel perfil = new JLabel(" ->Perfil");
        perfil.setBorder(BorderFactory.createEmptyBorder(10,20,0,0));
        perfil.setForeground(new Color(255,255,255,255));
        perfil.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getButton()==1){

                    System.out.println("adicionar logica depois");
                }}
        });
        perfil.setForeground(new Color(255,0,0,255));

        JMenu clientes = new JMenu("Clientes");
        clientes.setBorder(BorderFactory.createEmptyBorder(10,20,0,0));
        clientes.setForeground(new Color(255,255,255,255));

        JMenuItem cadastrarCliente = new JMenuItem("Cadastrar");
        cadastrarCliente.addActionListener( e->{
            new CadastroCliente();
            dispose();
        });
        clientes.add(cadastrarCliente);

        JMenuItem telasCliente = new JMenuItem("Tela Clientes");
        telasCliente.addActionListener(e->{
            TelaBase t = new TelaBase();
           t.homencliente();
            dispose();
        });
        clientes.add(telasCliente);


        JMenu relatorio = new JMenu("Relatorio");
        relatorio.setBorder(BorderFactory.createEmptyBorder(10,20,0,0));
        relatorio.setForeground(new Color(255,255,255,255));

        JMenuItem relatorioCliente = new JMenuItem("Clientes");
        relatorioCliente.addActionListener(e->{
            new RelatorioDoCliente();
            dispose();
        });
        relatorio.add(relatorioCliente);

        JMenuItem relatorioProduto = new JMenuItem("Produtos");
        relatorioProduto.addActionListener(e->{
            new RelatorioDoProduto();
            dispose();
        });
        relatorio.add(relatorioProduto);
        relatorio.add(relatorioProduto);
        JMenuItem relatoriotela = new JMenuItem("Tela Relatorio");
        relatoriotela.addActionListener(e->{
            TelaBase t = new TelaBase();
             t.homenrelatorio();
            dispose();
        });
        relatorio.add(relatoriotela);

        JPanel painelesquerdoinferior =new JPanel();
        painelesquerdoinferior.setBackground(new Color(53, 53, 53));
        painelesquerdoinferior.setBorder( BorderFactory.createMatteBorder( 0, 0, 0, 0, new Color(53, 53, 53)));

        painelesquerdosuperior.add(inicio);
        painelesquerdosuperior.add(produto);
        painelesquerdosuperior.add(perfil);
        painelesquerdosuperior.add(clientes);
        painelesquerdosuperior.add(relatorio);

        painelesquerdo.add(painelesquerdosuperior);
        painelesquerdo.add(painelesquerdoinferior);

        return painelesquerdo;
    }


    private JPanel informacoes() {
        JPanel coluna = new JPanel();
        coluna.setLayout(new BoxLayout(coluna, BoxLayout.Y_AXIS));
        coluna.setOpaque(false);
        coluna.setPreferredSize(new Dimension(448, 700));

        FotoCircular foto = new FotoCircular();
        foto.setAlignmentX(Component.CENTER_ALIGNMENT);
        coluna.add(foto);
        coluna.add(Box.createVerticalStrut(16));

        JLabel lblNome = new JLabel("Nome do Gestor");
        lblNome.setFont(F_TITLE);
        lblNome.setForeground(TEXT);
        lblNome.setAlignmentX(Component.CENTER_ALIGNMENT);
        coluna.add(lblNome);

        JLabel lblEmail = new JLabel("Gestor@exemplo.com");
        lblEmail.setFont(F_SMALL);
        lblEmail.setForeground(MUTED);
        lblEmail.setAlignmentX(Component.CENTER_ALIGNMENT);
        coluna.add(Box.createVerticalStrut(4));
        coluna.add(lblEmail);
        coluna.add(Box.createVerticalStrut(32));

        coluna.add(card());
        coluna.add(Box.createVerticalStrut(22));

        btnSalvar.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnSalvar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 52));
        btnSalvar.setPreferredSize(new Dimension(448, 52));
        coluna.add(btnSalvar);

        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setBackground(BG_MAIN);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.NORTH;
        gbc.weightx = 1;
        gbc.weighty = 1;
        gbc.insets = new Insets(60, 0, 0, 0);
        wrapper.add(coluna, gbc);
        return wrapper;
    }

    private PainelArredondado card() {
        PainelArredondado card = new PainelArredondado(24, BG_CARD, BORDER);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(new EmptyBorder(28, 38, 24, 38));
        card.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel titulo = new JLabel("Dados pessoais");
        titulo.setFont(F_BOLD);
        titulo.setForeground(TEXT);
        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(titulo);
        card.add(Box.createVerticalStrut(16));

        adicionarCampo(card, "Nome", txtNome);
        adicionarCampo(card, "E-mail", txtEmail);
        adicionarCampo(card, "Telefone", txtTelefone);
        adicionarCampo(card, "Endereço", txtEndereco);
        return card;
    }


    private void adicionarCampo(JPanel pai, String rotulo, TextoArredondado campo) {
        JLabel lbl = new JLabel(rotulo);
        lbl.setFont(F_SMALL);
        lbl.setForeground(MUTED);
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        pai.add(lbl);
        pai.add(Box.createVerticalStrut(6));

        campo.setAlignmentX(Component.LEFT_ALIGNMENT);
        campo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 46));
        campo.setPreferredSize(new Dimension(300, 46));
        pai.add(campo);
        pai.add(Box.createVerticalStrut(14));
    }

    private JPanel Footer() {
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 30));
        footer.setBackground(BG_SIDE);
        JLabel lbl = new JLabel("© 2026 Safe Life. Todos os direitos reservados.");
        lbl.setFont(F_SMALL);
        lbl.setForeground(new Color(0x666666));
        footer.add(lbl);
        return footer;
    }

    // painel com as bordas arredondados
    static class PainelArredondado extends JPanel {
        private final int raio;
        private final Color fundo, borda;

        PainelArredondado(int raio, Color fundo, Color borda) {
            this.raio = raio;
            this.fundo = fundo;
            this.borda = borda;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(fundo);
            g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, raio, raio);
            g2.setColor(borda);
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, raio, raio);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    // Campo de texto e o butão arredondado e funfando
    static class TextoArredondado extends JTextField {
        private final String hint;

        TextoArredondado(String hint) {
            this.hint = hint;          // não passa o texto para o super: o campo começa vazio
            setOpaque(false);
            setForeground(TEXT);
            setCaretColor(TEXT);
            setFont(F_TEXT);
            setBorder(new EmptyBorder(10, 16, 10, 16));
        }



        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(BG_MAIN);
            g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 16, 16);
            g2.dispose();

            super.paintComponent(g);

            if (getText().isEmpty()) {
                Graphics2D gh = (Graphics2D) g.create();
                gh.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                        RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                gh.setColor(new Color(0x6B6B6B));
                gh.setFont(getFont());
                FontMetrics fm = gh.getFontMetrics();
                int x = getInsets().left;
                int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
                gh.drawString(hint, x, y);
                gh.dispose();
            }

        }


        @Override
        protected void paintBorder(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(hasFocus() ? RED : BORDER);
            g2.setStroke(new BasicStroke(2f));
            g2.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 16, 16);
            g2.dispose();
        }
    }

    static class ButtonArredondado extends JButton {
        ButtonArredondado(String texto) {
            super(texto);
            setFont(F_BOLD);
            setForeground(TEXT);
            setFocusPainted(false);
            setBorderPainted(false);
            setContentAreaFilled(false);
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(getModel().isRollover() ? RED.brighter() : RED);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 14, 14);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    // parte da foto, provavelmente voce vai retirar
    static class FotoCircular extends JPanel {
        FotoCircular() {
            setOpaque(false);
            Dimension d = new Dimension(114, 114);
            setPreferredSize(d);
            setMaximumSize(d);
            setMinimumSize(d);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(new Color(0x141414));
            g2.fillOval(1, 1, getWidth() - 3, getHeight() - 3);
            g2.setColor(BORDER);
            g2.setStroke(new BasicStroke(3f));
            g2.drawOval(2, 2, getWidth() - 5, getHeight() - 5);

            g2.setFont(F_SMALL);
            g2.setColor(new Color(0x555555));
            FontMetrics fm = g2.getFontMetrics();
            String s = "foto";
            g2.drawString(s, (getWidth() - fm.stringWidth(s)) / 2,
                    (getHeight() + fm.getAscent() - fm.getDescent()) / 2);
            g2.dispose();
        }
    }}