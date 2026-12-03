package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class ReEstoque {
    static void main(String[] args) {
        new ReEstoque();
    }
    public ReEstoque(){

           JFrame reEstoque =new JFrame("ReEstoque");

        //toolkit e basicamente para pegar as informaçao da interfase grafica
        Dimension d =  Toolkit.getDefaultToolkit().getScreenSize();
        reEstoque.setSize(d.width,d.height);
        reEstoque.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        reEstoque.setLocationRelativeTo(null);

        reEstoque.setLayout(new BorderLayout());
        reEstoque.getContentPane().setBackground(Color.BLACK);


        JMenuBar rotbar = new JMenuBar();
        rotbar.setBackground(new Color(53, 53, 53));
        rotbar.setPreferredSize(new Dimension(d.width,40).getSize());
        rotbar.setBorder(BorderFactory.createEmptyBorder(0,20,0,0));

        JMenu arquivo = new JMenu("Arquivo");
        arquivo.setForeground(Color.WHITE);
        arquivo.setFont(new Font("arial",Font.PLAIN,13));

        JMenu menuAjuda = new JMenu("Ajuda");
        menuAjuda.setForeground(Color.WHITE);
        menuAjuda.setFont(new Font("arial",Font.PLAIN,13));


        JPanel partedecimadalogo=new JPanel();
        partedecimadalogo.setPreferredSize(new Dimension(d.width, 50));
        partedecimadalogo.setBackground(Color.BLACK);
        partedecimadalogo.setLayout(new BorderLayout());
        partedecimadalogo.setBorder(BorderFactory.createMatteBorder(0,0,1,0,new Color(53, 53, 53)));

        ImageIcon imagemlogo = new ImageIcon(new ImageIcon("src/imagem/logo2.jpeg")
                .getImage().getScaledInstance(200,200,1));
        JLabel logo = new JLabel(imagemlogo);
        logo.setBorder(BorderFactory.createEmptyBorder(23,0,0,0));


        JLabel gestor=new JLabel("Gestor: Admin");
        gestor.setBorder(BorderFactory.createMatteBorder(0,0,0,20,Color.black));

        JPanel painelesquerdo =new JPanel();
        painelesquerdo.setBackground(new Color(53, 53, 53));
        painelesquerdo.setPreferredSize(new Dimension(250,d.height));
        painelesquerdo.setLayout(new GridLayout(2,1));
        painelesquerdo.setBorder( BorderFactory.createMatteBorder( 0, 0, 0, 0,new Color(53, 53, 53)));
        JMenuBar painelesquerdosuperior =new JMenuBar();
        painelesquerdosuperior.setLayout(new GridLayout(7,1));

        painelesquerdosuperior.setBorder( BorderFactory.createMatteBorder( 0, 0, 0, 0, new Color(53, 53, 53)));

        painelesquerdosuperior.setBackground(new Color(53, 53, 53));
        JLabel inicio = new JLabel(" Inicio");
        inicio.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getButton()==1){
                    new Home();
                    reEstoque.dispose();
                    System.out.println("adicionar logica depois");
                }}
        });
        inicio.setBorder(BorderFactory.createEmptyBorder(10,20,0,0));
        inicio.setForeground(new Color(255,255,255,255));

        JMenu produto = new JMenu("->Produtos");
        produto.setBorder(BorderFactory.createEmptyBorder(10,20,0,0));
        produto.setForeground(new Color(255,0,0,255));

        JMenuItem cadastrar = new JMenuItem("Cadastrar");
        cadastrar.addActionListener(e->{
            new CadastroProduto();
            reEstoque.dispose();
        });
        produto.add(cadastrar);

        JMenuItem telasProdutos = new JMenuItem("Tela Produtos");
        telasProdutos.addActionListener(e->{
            TelaBase t = new TelaBase();
             t.homenproduto();
            reEstoque.dispose();
        });
        produto.add(telasProdutos);

        JMenuItem pedirResEstoque = new JMenuItem("Pedir re-estoque");
        pedirResEstoque.setForeground(new Color(150,0,0,255));
        produto.add(pedirResEstoque);

        JLabel perfil = new JLabel(" Perfil");
        perfil.setBorder(BorderFactory.createEmptyBorder(10,20,0,0));
        perfil.setForeground(new Color(255,255,255,255));
        perfil.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getButton()==1){
                    new PerfilGestor().setVisible(true);
                    reEstoque.dispose();
                }}
        });

        JMenu clientes = new JMenu("Clientes");
        clientes.setBorder(BorderFactory.createEmptyBorder(10,20,0,0));
        clientes.setForeground(new Color(255,255,255,255));

        JMenuItem cadastrarCliente = new JMenuItem("Cadastrar");
        cadastrarCliente.addActionListener(e->{
            new CadastroCliente();
            reEstoque.dispose();
        });
        clientes.add(cadastrarCliente);

        JMenuItem telasCliente = new JMenuItem("Tela Clientes");
        telasCliente.addActionListener(e->{
            TelaBase t = new TelaBase();
            t.homencliente();
            reEstoque.dispose();
        });
        clientes.add(telasCliente);


        JMenu relatorio = new JMenu("Relatorio");
        relatorio.setBorder(BorderFactory.createEmptyBorder(10,20,0,0));
        relatorio.setForeground(new Color(255,255,255,255));

        JMenuItem relatorioCliente = new JMenuItem("Clientes");
        relatorioCliente.addActionListener(e->{
            new RelatorioDoCliente();
            reEstoque.dispose();
        });
        relatorio.add(relatorioCliente);

        JMenuItem relatorioProduto = new JMenuItem("Produtos");
        relatorioProduto.addActionListener(e->{
            new RelatorioDoProduto();
            reEstoque.dispose();
        });
        relatorio.add(relatorioProduto);

        relatorio.add(relatorioProduto);
        JMenuItem relatoriotela = new JMenuItem("Tela Relatorio");
        relatoriotela.addActionListener(e->{
            TelaBase t = new TelaBase();
             t.homenrelatorio();
            reEstoque.dispose();
        });
        relatorio.add(relatoriotela);
        JPanel painelesquerdoinferior =new JPanel();
        painelesquerdoinferior.setBackground(new Color(53, 53, 53));
        painelesquerdoinferior.setBorder( BorderFactory.createMatteBorder( 0, 0, 0, 0, new Color(53, 53, 53)));



        JPanel painelCentralexterno =new JPanel();
        painelCentralexterno.setLayout(new BorderLayout());
        painelCentralexterno.setBorder( BorderFactory.createEmptyBorder( 1, 0, 0, 0));
        painelCentralexterno.setBackground(new Color(53,53,53));

        JPanel painelCentralinterno = new JPanel();
        painelCentralinterno.setLayout(new BorderLayout());
        painelCentralinterno.setBorder( BorderFactory.createEmptyBorder( 5, 0, 0, 0));

        painelCentralexterno.add(painelCentralinterno,BorderLayout.CENTER);
        painelCentralinterno.setBackground(Color.BLACK);



        JPanel textopedir=new JPanel();
        textopedir.setLayout(new BorderLayout());
        textopedir.setBackground(Color.BLACK);
        painelCentralinterno.add(textopedir,BorderLayout.NORTH);

        JLabel pedireestoque = new JLabel("Pedir Re-estoque");
        pedireestoque.setForeground( Color.WHITE);
        pedireestoque.setFont(new Font("Arial", Font.BOLD,20));
       pedireestoque.setHorizontalAlignment(SwingConstants.CENTER);
        pedireestoque.setVerticalAlignment(SwingConstants.CENTER);
        textopedir.add(pedireestoque,BorderLayout.CENTER);

        JPanel partecentralinternatodo = new JPanel();
        partecentralinternatodo.setLayout(new BorderLayout());

        partecentralinternatodo.setBackground(Color.BLACK);
        painelCentralinterno.add(partecentralinternatodo,BorderLayout.CENTER);

        JPanel partecentralinternaesquerda = new JPanel();
        partecentralinternaesquerda.setBackground(Color.BLACK);
        partecentralinternaesquerda.setBorder(BorderFactory.createEmptyBorder(20,20,100,60));
        partecentralinternatodo.add(partecentralinternaesquerda,BorderLayout.CENTER);
        partecentralinternaesquerda.setLayout(new BorderLayout());

        JPanel parteinterna =new JPanel();
        parteinterna.setBackground(Color.BLACK);
        partecentralinternaesquerda.add(parteinterna,BorderLayout.CENTER);
        parteinterna.setLayout(new BorderLayout(10,10));

        JPanel parteinternaesquerda = new JPanel(){
            @Override
            protected void paintComponent(Graphics g ){
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0,0,getWidth(),getHeight(),30,30);
                g2.dispose();
            }};
        parteinternaesquerda.setBackground(new Color(53,53,53));
        parteinternaesquerda.setOpaque(false);
        parteinterna.add(parteinternaesquerda , BorderLayout.CENTER);
        parteinternaesquerda.setLayout(new BorderLayout(10,10));
        parteinternaesquerda.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        JPanel produtos = new JPanel();
        produtos.setBackground(new Color(53,53,53));
        parteinternaesquerda.add(produtos, BorderLayout.NORTH);
        produtos.setLayout(new BorderLayout());

        JLabel textproduto = new JLabel("Buscar Produto");
        textproduto.setForeground(Color.white);
        produtos.add(textproduto,BorderLayout.NORTH);

        JPanel bordadeProduto = new JPanel(){
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.dispose();
                super.paintComponent(g);

            }
        };
        bordadeProduto.setLayout(new BorderLayout());
        bordadeProduto.setBorder(BorderFactory.createEmptyBorder(1,1,1,1));
        bordadeProduto.setOpaque(false);
        bordadeProduto.setBackground(Color.GRAY);
        produtos.add(bordadeProduto,BorderLayout.CENTER);

        JTextField buscarproduto = new JTextField(){
            @Override
            protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON
                );
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.dispose();
                super.paintComponent(g);

        }
    };;
    buscarproduto.setForeground(Color.white);
    buscarproduto.setOpaque(false);
        buscarproduto.setBorder(BorderFactory.createEmptyBorder(5, 12, 5, 12));
buscarproduto.setBackground(Color.BLACK);
        bordadeProduto.add(buscarproduto);
        bordadeProduto.setPreferredSize(new Dimension(100,40));

        JPanel partecentralcentral = new JPanel();
        partecentralcentral.setBackground(new Color(53,53,53));
        partecentralcentral.setLayout(new BorderLayout());
        parteinternaesquerda.add(partecentralcentral,BorderLayout.CENTER);


        JPanel partecentralinternadecaracteristica = new JPanel();
        partecentralcentral.add(partecentralinternadecaracteristica,BorderLayout.NORTH);
        partecentralinternadecaracteristica.setLayout(new BorderLayout());
        partecentralinternadecaracteristica.setBackground(new Color(53,53,53));

        JLabel unminimaa = new JLabel("estoque atual 5 un");
        unminimaa.setForeground(Color.red);
        partecentralinternadecaracteristica.add(unminimaa,BorderLayout.LINE_END);

        JPanel bordadecaracteristicadeproduto = new JPanel(){
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.dispose();
                super.paintComponent(g);

            }
        };
        bordadecaracteristicadeproduto.setLayout(new BorderLayout());
        bordadecaracteristicadeproduto.setBorder(BorderFactory.createEmptyBorder(1,1,1,1));
        bordadecaracteristicadeproduto.setOpaque(false);
        bordadecaracteristicadeproduto.setBackground(Color.GRAY);
        partecentralinternadecaracteristica.add(bordadecaracteristicadeproduto,BorderLayout.NORTH);

        JPanel caracteristicadeproduto = new JPanel(){
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.dispose();
                super.paintComponent(g);

            }
        };;

        caracteristicadeproduto.setOpaque(false);
        caracteristicadeproduto.setBackground(Color.BLACK);
        caracteristicadeproduto.setLayout(new BorderLayout());
        caracteristicadeproduto.setBorder(BorderFactory.createEmptyBorder(15,15,15,15));

        bordadecaracteristicadeproduto.add(caracteristicadeproduto);


        JLabel nameproduto = new JLabel("Nome Do Produto");
        nameproduto.setForeground(Color.white);
        caracteristicadeproduto.add(nameproduto,BorderLayout.NORTH);
        nameproduto.setFont(new Font("arial",Font.BOLD,13));

        JLabel caracteristicadepedido = new JLabel("Descriçao");
        caracteristicadepedido.setForeground(Color.white);
        caracteristicadeproduto.add(caracteristicadepedido,BorderLayout.CENTER);
        caracteristicadepedido.setFont(new Font("arial",Font.BOLD,10));


        JPanel painelcentralcentralinferior= new JPanel();

        partecentralcentral.add(painelcentralcentralinferior,BorderLayout.CENTER);
        painelcentralcentralinferior.setBorder(BorderFactory.createEmptyBorder(10,0,0,0));
        painelcentralcentralinferior.setLayout(new BorderLayout());
        painelcentralcentralinferior.setBackground(new Color(53,53,53));


        JPanel movimentos = new JPanel();
        movimentos.setLayout(new GridLayout(1,2,10,10));
        painelcentralcentralinferior.add(movimentos,BorderLayout.NORTH);
        movimentos.setBackground(new Color(53,53,53));

        JPanel quantidadeadd = new JPanel();
        quantidadeadd.setBackground(new Color(53,53,53));
        quantidadeadd.setLayout(new BorderLayout());
        movimentos.add(quantidadeadd);

        JLabel qadd = new JLabel("Quantidade  Adicionar");
        qadd.setForeground(Color.white);
        qadd.setFont(new Font("arial",Font.BOLD,10));
        quantidadeadd.add(qadd,BorderLayout.NORTH);

        JPanel bordainputqadd = new JPanel(){
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.dispose();
                super.paintComponent(g);

            }
        };
        bordainputqadd.setForeground(Color.white);
        bordainputqadd.setLayout(new BorderLayout());
        bordainputqadd.setBorder(BorderFactory.createEmptyBorder(1,1,1,1));
        bordainputqadd.setOpaque(false);
        bordainputqadd.setBackground(Color.GRAY);
        quantidadeadd.add(bordainputqadd,BorderLayout.CENTER);

        JTextField inputqadd = new JTextField(){
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.dispose();
                super.paintComponent(g);

            }
        };;
        inputqadd.setForeground(Color.white);
        inputqadd.setOpaque(false);
        inputqadd.setBorder(BorderFactory.createEmptyBorder(5, 12, 5, 12));
        inputqadd.setBackground(Color.BLACK);
        inputqadd.setPreferredSize(new Dimension(100,40));
        bordainputqadd.add(inputqadd,BorderLayout.CENTER);




        JPanel estoqueaposentrada = new JPanel();
        estoqueaposentrada.setBackground(new Color(53,53,53));
        estoqueaposentrada.setLayout(new BorderLayout());
        movimentos.add(estoqueaposentrada);

        JLabel entrada = new JLabel("Estoque apos entrada");

        entrada.setForeground(Color.white);
        entrada.setFont(new Font("arial",Font.BOLD,10));
        estoqueaposentrada.add(entrada,BorderLayout.NORTH);

        JPanel bordainputEntrada = new JPanel(){
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.dispose();
                super.paintComponent(g);

            }
        };
        bordainputEntrada.setForeground(Color.white);
        bordainputEntrada.setLayout(new BorderLayout());
        bordainputEntrada.setBorder(BorderFactory.createEmptyBorder(1,1,1,1));
        bordainputEntrada.setOpaque(false);
        bordainputEntrada.setBackground(Color.GRAY);
        estoqueaposentrada.add(bordainputEntrada,BorderLayout.CENTER);

        JTextField inputestoque = new JTextField(){
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.dispose();
                super.paintComponent(g);

            }
        };;
        inputestoque.setForeground(Color.white);
        inputestoque.setOpaque(false);
        inputestoque.setBorder(BorderFactory.createEmptyBorder(5, 12, 5, 12));
        inputestoque.setBackground(Color.BLACK);
        inputestoque.setPreferredSize(new Dimension(100,40));
        bordainputEntrada.add(inputestoque,BorderLayout.CENTER);



       JPanel painelcentralcentralinferiorinferior=new JPanel();
        painelcentralcentralinferiorinferior.setBorder(BorderFactory.createEmptyBorder(10,0,0,0));
        painelcentralcentralinferior.add(painelcentralcentralinferiorinferior,BorderLayout.CENTER);
        painelcentralcentralinferiorinferior.setLayout(new BorderLayout());

        JLabel obs = new JLabel("Observção(opcional)");
        obs.setFont(new Font("arial",Font.BOLD,13));
        obs.setForeground(Color.white);
        painelcentralcentralinferior.add(obs,BorderLayout.NORTH);

        JPanel bordainputobs = new JPanel(){
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.dispose();
                super.paintComponent(g);

            }
        };
        bordainputobs.setLayout(new BorderLayout());
        bordainputobs.setBorder(BorderFactory.createEmptyBorder(1,1,1,1));
        bordainputobs.setOpaque(false);
        bordainputobs.setBackground(Color.GRAY);
        painelcentralcentralinferior.add(bordainputobs,BorderLayout.CENTER);

        JTextArea inputobs = new JTextArea() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.dispose();
                super.paintComponent(g);
            }
        };

        inputobs.setLineWrap(true);
        inputobs.setOpaque(false);
        inputobs.setBackground(Color.BLACK);
        inputobs.setFont(new Font("Arial", Font.PLAIN, 15));
        inputobs.setForeground(Color.white);
        inputobs.setBorder(BorderFactory.createEmptyBorder(5, 12, 5, 12));
        inputobs.setPreferredSize(new Dimension(250, 180));
        bordainputobs.add(inputobs,BorderLayout.CENTER);
        inputobs.setPreferredSize(new Dimension(250, Toolkit.getDefaultToolkit().getScreenSize().height - 800 + 180));



        JPanel parteinternadireito = new JPanel();
        parteinternadireito.setLayout(new BorderLayout(10,10));
        parteinternadireito.setPreferredSize(new Dimension(400,Toolkit.getDefaultToolkit().getScreenSize().height));
        parteinterna.add(parteinternadireito , BorderLayout.LINE_END);
        parteinternadireito.setBackground(Color.BLACK);

        JLabel entradarecente = new JLabel("Entradas Recentes");
        entradarecente.setBackground(Color.BLACK);
        entradarecente.setForeground(Color.WHITE);
        entradarecente.setFont(new Font("arial",Font.BOLD,20));
        entradarecente.setVerticalAlignment(SwingConstants.CENTER);
        entradarecente.setHorizontalAlignment(SwingConstants.CENTER);
        parteinternadireito.add(entradarecente,BorderLayout.NORTH);

        JPanel esquerxaCentral = new JPanel(){
            @Override
            protected void paintComponent(Graphics g ){
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0,0,getWidth(),getHeight(),30,30);
                g2.dispose();
            }};
        esquerxaCentral.setBackground(new Color(53,53,53));
        esquerxaCentral.setOpaque(false);
        parteinternadireito.add(esquerxaCentral,BorderLayout.CENTER);




        JButton confirmar = new JButton("Confirmar Entrada em Estoque");
        confirmar.setPreferredSize(new Dimension(390,50));
        confirmar.setBackground(new Color(0,255,0));
        confirmar.setForeground(Color.BLACK);
        parteinternadireito.add(confirmar,BorderLayout.SOUTH);

        painelesquerdosuperior.add(inicio);
        painelesquerdosuperior.add(produto);
        painelesquerdosuperior.add(perfil);
        painelesquerdosuperior.add(clientes);
        painelesquerdosuperior.add(relatorio);

        painelesquerdo.add(painelesquerdosuperior);
        painelesquerdo.add(painelesquerdoinferior);
        partedecimadalogo.add(   logo, BorderLayout.CENTER);
        partedecimadalogo.add(gestor,BorderLayout.EAST);
        reEstoque.add(rotbar);
        reEstoque.add(partedecimadalogo, BorderLayout.NORTH);
        rotbar.add(arquivo);
        rotbar.add(menuAjuda);
        reEstoque.setJMenuBar(rotbar);
        reEstoque.add(painelesquerdo,BorderLayout.WEST);
        reEstoque.setVisible(true);
        reEstoque.add(painelCentralexterno);
    }
}
