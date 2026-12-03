package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;


public class CadastroProduto extends Component {
   public static void main(String[] args) {
        new CadastroProduto();
    }
    public CadastroProduto(){

          JFrame cadastroProduto =new JFrame("Cadastro do Produto");

        //toolkit e basicamente para pegar as informaçao da interfase grafica
        Dimension d =  Toolkit.getDefaultToolkit().getScreenSize();
        cadastroProduto.setSize(d.width,d.height);
        cadastroProduto.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        cadastroProduto.setLocationRelativeTo(null);

        cadastroProduto.setLayout(new BorderLayout());
        cadastroProduto.getContentPane().setBackground(Color.BLACK);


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
        JLabel inicio = new JLabel("Inicio");
        inicio.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getButton()==1){
                    new Home();
                    cadastroProduto.dispose();
                }}
        });
        inicio.setBorder(BorderFactory.createEmptyBorder(10,20,0,0));
        inicio.setForeground(new Color(255,255,255,255));

        JMenu produto = new JMenu("->Produtos");
        produto.setBorder(BorderFactory.createEmptyBorder(10,20,0,0));
        produto.setForeground(new Color(255,0,0,255));

        JMenuItem cadastrar = new JMenuItem("Cadastrar");
        cadastrar.setForeground(new Color(150,0,0,255));
        produto.add(cadastrar);

        JMenuItem telasProdutos = new JMenuItem("Tela Produtos");
        telasProdutos.addActionListener(e->{
            TelaBase t = new TelaBase();
             t.homenproduto();
            cadastroProduto.dispose();
        });
        produto.add(telasProdutos);

        JMenuItem pedirResEstoque = new JMenuItem("Pedir re-estoque");
        pedirResEstoque.addActionListener(e->{
            new ReEstoque();
            cadastroProduto.dispose();
        });
        produto.add(pedirResEstoque);

        JLabel perfil = new JLabel(" Perfil");
        perfil.setBorder(BorderFactory.createEmptyBorder(10,20,0,0));
        perfil.setForeground(new Color(255,255,255,255));
        perfil.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getButton()==1){

                    new PerfilGestor().setVisible(true);
                    cadastroProduto.dispose();
                }}
        });

        JMenu clientes = new JMenu("Clientes");
        clientes.setBorder(BorderFactory.createEmptyBorder(10,20,0,0));
        clientes.setForeground(new Color(255,255,255,255));

        JMenuItem cadastrarCliente = new JMenuItem("Cadastrar");
        cadastrarCliente.addActionListener(e->{
            new CadastroCliente();
            cadastroProduto.dispose();
        });
        clientes.add(cadastrarCliente);

        JMenuItem telasCliente = new JMenuItem("Tela Clientes");
        telasCliente.addActionListener(e->{
            TelaBase t = new TelaBase();
           t.homencliente();;
            cadastroProduto.dispose();
        });
        clientes.add(telasCliente);


        JMenu relatorio = new JMenu("Relatorio");
        relatorio.setBorder(BorderFactory.createEmptyBorder(10,20,0,0));
        relatorio.setForeground(new Color(255,255,255,255));

        JMenuItem relatorioCliente = new JMenuItem("Clientes");
        relatorioCliente.addActionListener(e->{
            new RelatorioDoCliente();
            cadastroProduto.dispose();
        });
        relatorio.add(relatorioCliente);

        JMenuItem relatorioProduto = new JMenuItem("Produtos");
        relatorioProduto.addActionListener(e->{
            new RelatorioDoProduto();
            cadastroProduto.dispose();
        });
        relatorio.add(relatorioProduto);
        relatorio.add(relatorioProduto);
        JMenuItem relatoriotela = new JMenuItem("Tela Relatorio");
        relatoriotela.addActionListener(e->{
            TelaBase t = new TelaBase();
           t.homenrelatorio();
            cadastroProduto.dispose();
        });
        relatorio.add(relatoriotela);

        JPanel painelesquerdoinferior =new JPanel();
        painelesquerdoinferior.setBackground(new Color(53, 53, 53));
        painelesquerdoinferior.setBorder( BorderFactory.createMatteBorder( 0, 0, 0, 0, new Color(53, 53, 53)));

JPanel painelCentralexterno =new JPanel();
painelCentralexterno.setLayout(new BorderLayout());
painelCentralexterno.setBackground(Color.BLACK);
painelCentralexterno.setBorder(BorderFactory.createEmptyBorder(0,50,50,50));

        JPanel painelCentralinterno =new JPanel();
        painelCentralinterno.setBackground(Color.black);
        painelCentralinterno.setLayout(new BorderLayout(10,10));



        JPanel textopainelCentral =new JPanel();
        painelCentralinterno.add(textopainelCentral,BorderLayout.NORTH);
        textopainelCentral.setBackground(Color.black);
        textopainelCentral.setLayout(new GridLayout(2,1));

        JLabel textoProdutocadastrado = new JLabel("Produto/Cadastrado");

        textopainelCentral.add(textoProdutocadastrado);

        JLabel textocadastradodeProduto = new JLabel("Cadastrado de Produto");
        textocadastradodeProduto.setFont(new Font("arial",Font.BOLD,22));
        textocadastradodeProduto.setForeground(Color.white);
        textopainelCentral.add(textocadastradodeProduto);

        JPanel painelcentralcentral=new JPanel(){
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 =(Graphics2D) g.create();
                g2.setColor(getBackground());
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
            g2.fillRoundRect(0,0,getWidth(),getHeight(),30,30);
            g2.dispose();
            }
        };
        painelcentralcentral.setBorder(BorderFactory.createEmptyBorder(40,40,40,40));
        painelcentralcentral.setLayout(new BorderLayout());

        JPanel panelcentralcentralsuperior =new JPanel();
        panelcentralcentralsuperior.setLayout(new BorderLayout(20,20));
        panelcentralcentralsuperior.setBackground(new Color(53,53,53));
        painelcentralcentral.add(panelcentralcentralsuperior,BorderLayout.NORTH);

        JPanel panelcentralcentralsuperioresquerdo =new JPanel();
            panelcentralcentralsuperioresquerdo.setBackground(new Color(53,53,53));
        panelcentralcentralsuperioresquerdo.setLayout(new BorderLayout());
        panelcentralcentralsuperior.add(panelcentralcentralsuperioresquerdo,BorderLayout.LINE_START);

        JLabel codsku=new JLabel("Codigo(SKU)");
        panelcentralcentralsuperioresquerdo.add(codsku,BorderLayout.NORTH);
        codsku.setForeground(Color.white);
        painelcentralcentral.setOpaque(false);
        painelcentralcentral.setBackground(new Color(53,53,53));
        codsku.setPreferredSize(new Dimension(200,20));

        JPanel bordainputcodsku = new JPanel(){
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
        bordainputcodsku.setLayout(new BorderLayout());
        bordainputcodsku.setBorder(BorderFactory.createEmptyBorder(1,1,1,1));
        bordainputcodsku.setOpaque(false);
        bordainputcodsku.setBackground(Color.WHITE);
        panelcentralcentralsuperioresquerdo.add(bordainputcodsku);



        JTextField inputcodsku = new JTextField() {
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

        inputcodsku.setOpaque(false);
        inputcodsku.setBackground(Color.BLACK);
        inputcodsku.setFont(new Font("Arial", Font.PLAIN, 15));
        inputcodsku.setForeground(Color.WHITE);
        inputcodsku.setBorder(BorderFactory.createEmptyBorder(5, 12, 5, 12));
        inputcodsku.setPreferredSize(new Dimension(250, 30));
        bordainputcodsku.add(inputcodsku,BorderLayout.CENTER);



        JPanel panelcentralcentralsuperiorcentral = new JPanel();
        panelcentralcentralsuperiorcentral.setBackground(new Color(53,53,53));
        panelcentralcentralsuperior.add(panelcentralcentralsuperiorcentral,BorderLayout.CENTER);
        panelcentralcentralsuperiorcentral.setLayout(new BorderLayout());




        JLabel nomeDoProduto=new JLabel("Nome do produto");
        panelcentralcentralsuperiorcentral.add(nomeDoProduto,BorderLayout.NORTH);
        nomeDoProduto.setForeground(Color.white);
        nomeDoProduto.setPreferredSize(new Dimension(200,20));

        JPanel bordanomeDoProduto = new JPanel(){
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
        bordanomeDoProduto.setLayout(new BorderLayout());
        bordanomeDoProduto.setBorder(BorderFactory.createEmptyBorder(1,1,1,1));
        bordanomeDoProduto.setOpaque(false);
        bordanomeDoProduto.setBackground(Color.WHITE);
        panelcentralcentralsuperiorcentral.add(bordanomeDoProduto,BorderLayout.CENTER);



        JTextField inputnomeDoProduto = new JTextField() {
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

        inputnomeDoProduto.setOpaque(false);
        inputnomeDoProduto.setBackground(Color.black);
        inputnomeDoProduto.setFont(new Font("Arial", Font.PLAIN, 15));
        inputnomeDoProduto.setForeground(Color.white);
        inputnomeDoProduto.setBorder(BorderFactory.createEmptyBorder(5, 12, 5, 12));
        bordanomeDoProduto.add(inputnomeDoProduto,BorderLayout.CENTER);

        JPanel panelcentralcentralcentral =new JPanel();
        panelcentralcentralcentral.setLayout(new BorderLayout(20,20));
        panelcentralcentralcentral.setBorder(BorderFactory.createEmptyBorder(10,0,10,0));
        panelcentralcentralcentral.setBackground(new Color(53,53,53));
        painelcentralcentral.add(panelcentralcentralcentral,BorderLayout.CENTER);


        JPanel panelcategoria =new JPanel();
        panelcategoria.setBackground(new Color(53,53,53));
        panelcategoria.setLayout(new BorderLayout());
        panelcategoria.setBorder(BorderFactory.createEmptyBorder(0,0,0,0));
        panelcentralcentralcentral.add(panelcategoria,BorderLayout.NORTH);

        JLabel textocategoria = new JLabel();
        textocategoria.setText("Selecione a Categoria");
        textocategoria.setForeground(Color.WHITE);
        panelcategoria.add(textocategoria,BorderLayout.NORTH);


        JMenuBar  bordaintensCategoria = new JMenuBar (){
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
        bordaintensCategoria.setLayout(new BorderLayout());
        bordaintensCategoria.setBorder(BorderFactory.createEmptyBorder(1,1,1,1));
        bordaintensCategoria.setOpaque(false);
        bordaintensCategoria.setBackground(Color.WHITE);
        panelcategoria.add(bordaintensCategoria,BorderLayout.CENTER);

        JMenu intensCategoria=new JMenu(){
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
                };
        };

        intensCategoria.setOpaque(false);
        intensCategoria.setPreferredSize(new Dimension(intensCategoria.getWidth(),30));
        intensCategoria.setBorder(BorderFactory.createEmptyBorder(0,0,0,0));
        intensCategoria.setBackground(Color.black);
        intensCategoria.setForeground(Color.white);
        bordaintensCategoria.add(intensCategoria,BorderLayout.CENTER);
       
        JMenuItem i = new JMenuItem("exemplo a");
        i.addActionListener(e->intensCategoria.setText(i.getText()));
        intensCategoria.add(i);

        JMenuItem inserirnatabelacategoria=new JMenuItem("add");
        inserirnatabelacategoria.addActionListener(e->{
            String add = JOptionPane.showInputDialog(null,"Nome da categoria a ser adicionado").toUpperCase().trim();
        if (!add.isEmpty()) {
            JMenuItem categorianew = new JMenuItem(add);
          intensCategoria.setText(add);
          categorianew.addActionListener(n->intensCategoria.setText(categorianew.getText()));
            intensCategoria.add(categorianew,intensCategoria.getMenuComponentCount()-1);
                  }

        });
        intensCategoria.add(inserirnatabelacategoria,intensCategoria.getMenuComponentCount());

        JPanel paineldescricaoeestoqueemin = new JPanel();
        paineldescricaoeestoqueemin.setBackground(new Color(53,53,53));
        paineldescricaoeestoqueemin.setLayout(new BorderLayout());
        panelcentralcentralcentral.add(paineldescricaoeestoqueemin,BorderLayout.CENTER);

        JPanel paineldescricao =new JPanel();
        paineldescricaoeestoqueemin.add(paineldescricao,BorderLayout.NORTH);
        paineldescricao.setBorder(BorderFactory.createEmptyBorder(0,0,0,0));
        paineldescricao.setBackground(new Color(53,53,53));

        paineldescricao.setLayout(new BorderLayout());

        JLabel textodescricao=new JLabel("Descrição");
        textodescricao.setForeground(Color.white);
        textodescricao.setOpaque(false);
        textodescricao.setBackground(new Color(53,53,53));

        paineldescricao.add(textodescricao,BorderLayout.NORTH);

        JPanel bordainputdescricao = new JPanel(){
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
        bordainputdescricao.setLayout(new BorderLayout());
        bordainputdescricao.setBorder(BorderFactory.createEmptyBorder(1,1,1,1));
        bordainputdescricao.setOpaque(false);
        bordainputdescricao.setBackground(Color.WHITE);
        paineldescricao.add(bordainputdescricao,BorderLayout.CENTER);

        JTextArea inputdescricao = new JTextArea() {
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

        inputdescricao.setLineWrap(true);
        inputdescricao.setOpaque(false);
        inputdescricao.setBackground(Color.BLACK);
        inputdescricao.setFont(new Font("Arial", Font.PLAIN, 15));
        inputdescricao.setForeground(Color.white);
        inputdescricao.setBorder(BorderFactory.createEmptyBorder(5, 12, 5, 12));
        inputdescricao.setPreferredSize(new Dimension(250, 180));
        bordainputdescricao.add(inputdescricao,BorderLayout.CENTER);
        inputdescricao.setPreferredSize(new Dimension(250, Toolkit.getDefaultToolkit().getScreenSize().height - 800 + 180));

        Timer t = new Timer(1000,e->{

            inputdescricao.setPreferredSize(new Dimension( 250,  Toolkit.getDefaultToolkit().getScreenSize().height-800+180
            ));


            });
        t.start();

        JPanel duasopcioens = new JPanel();
        paineldescricaoeestoqueemin.add(duasopcioens,BorderLayout.SOUTH);
        duasopcioens.setBackground(new Color(53,53,53));
        duasopcioens.setLayout(new GridLayout(2,2, 10,1));


        JLabel textEstoqueminimo =new JLabel("Estoque minimo");
        duasopcioens.add(textEstoqueminimo,BorderLayout.NORTH);
        textEstoqueminimo.setForeground(Color.white);
        textEstoqueminimo.setOpaque(false);
        textEstoqueminimo.setBackground(new Color(53,53,53));
        textEstoqueminimo.setPreferredSize(new Dimension(200,20));



        JLabel quantidadeDeEstoque=new JLabel("Quantidade de estoque");
        duasopcioens.add(quantidadeDeEstoque,BorderLayout.NORTH);
        quantidadeDeEstoque.setForeground(Color.white);
        quantidadeDeEstoque.setOpaque(false);
        quantidadeDeEstoque.setBackground(new Color(53,53,53));
        quantidadeDeEstoque.setPreferredSize(new Dimension(200,20));

        JPanel bordainputEstoqueminimo = new JPanel(){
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
        bordainputEstoqueminimo.setLayout(new BorderLayout());
        bordainputEstoqueminimo.setBorder(BorderFactory.createEmptyBorder(1,1,1,1));
        bordainputEstoqueminimo.setOpaque(false);
        bordainputEstoqueminimo.setBackground(Color.WHITE);
        duasopcioens.add(bordainputEstoqueminimo,BorderLayout.CENTER);


        JFormattedTextField inputEstoqueminimo = new JFormattedTextField() {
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



        inputEstoqueminimo.setOpaque(false);
        inputEstoqueminimo.setBackground(Color.BLACK);
        inputEstoqueminimo.setFont(new Font("Arial", Font.PLAIN, 15));
        inputEstoqueminimo.setForeground(Color.WHITE);
        inputEstoqueminimo.setBorder(BorderFactory.createEmptyBorder(5, 12, 5, 12));
        inputEstoqueminimo.setPreferredSize(new Dimension(250, 30));
        bordainputEstoqueminimo.add(inputEstoqueminimo,BorderLayout.CENTER);


        JPanel bordainputquantidadeDeEstoque = new JPanel(){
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
        bordainputquantidadeDeEstoque.setLayout(new BorderLayout());
        bordainputquantidadeDeEstoque.setBorder(BorderFactory.createEmptyBorder(1,1,1,1));
        bordainputquantidadeDeEstoque.setOpaque(false);
        bordainputquantidadeDeEstoque.setBackground(Color.WHITE);
        duasopcioens.add(bordainputquantidadeDeEstoque,BorderLayout.CENTER);

        JFormattedTextField inputquantidadeDeEstoque = new JFormattedTextField() {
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

        inputquantidadeDeEstoque.setOpaque(false);
        inputquantidadeDeEstoque.setBackground(Color.BLACK);
        inputquantidadeDeEstoque.setFont(new Font("Arial", Font.PLAIN, 15));
        inputquantidadeDeEstoque.setForeground(Color.white);
        inputquantidadeDeEstoque.setBorder(BorderFactory.createEmptyBorder(5, 12, 5, 12));

        bordainputquantidadeDeEstoque.add(inputquantidadeDeEstoque,BorderLayout.CENTER);



        JPanel duasbotao = new JPanel();
        painelcentralcentral.add(duasbotao,BorderLayout.SOUTH);
        duasbotao.setBackground(new Color(53,53,53));
        duasbotao.setLayout(new GridLayout(1,2, 10,1));




        JButton salvarproduto = new JButton("Salvar Produto") {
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
        salvarproduto.setFont(new Font("Arial", Font.PLAIN, 15));
        salvarproduto.setOpaque(false);
        salvarproduto.setBackground(Color.red);
        salvarproduto.setForeground(Color.WHITE);
        salvarproduto.setBorder(BorderFactory.createEmptyBorder(5, 12, 5, 12));
        salvarproduto.setPreferredSize(new Dimension(250, 45));
        duasbotao.add(salvarproduto,BorderLayout.CENTER);

        JPanel bordacanselar = new JPanel(){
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
        bordacanselar.setLayout(new BorderLayout());
        bordacanselar.setBorder(BorderFactory.createEmptyBorder(1,1,1,1));
        bordacanselar.setOpaque(false);
        bordacanselar.setBackground(Color.WHITE);
        duasbotao.add(bordacanselar,BorderLayout.CENTER);

        JButton canselar = new JButton("Cancelar") {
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
        canselar.setFont(new Font("Arial", Font.PLAIN, 15));
        canselar.setOpaque(false);

        canselar.setBorder(BorderFactory.createEmptyBorder(5, 12, 5, 12));
        canselar.setPreferredSize(new Dimension(250, 45));
        canselar.setBackground(Color.black);
        canselar.setForeground(Color.WHITE);
        bordacanselar.add(canselar,BorderLayout.CENTER);




        painelCentralinterno.add(painelcentralcentral,BorderLayout.CENTER);
        painelCentralexterno.add(painelCentralinterno,BorderLayout.CENTER);
        painelcentralcentral.setOpaque(false);
        painelcentralcentral.setBackground(new Color(53,53,53));



        painelesquerdosuperior.add(inicio);
        painelesquerdosuperior.add(produto);
        painelesquerdosuperior.add(perfil);
        painelesquerdosuperior.add(clientes);
        painelesquerdosuperior.add(relatorio);
        painelesquerdo.add(painelesquerdosuperior);
        painelesquerdo.add(painelesquerdoinferior);
        partedecimadalogo.add(logo,BorderLayout.CENTER);
        partedecimadalogo.add(gestor,BorderLayout.EAST);
        cadastroProduto.add(rotbar);
        cadastroProduto.add(partedecimadalogo, BorderLayout.NORTH);
        rotbar.add(arquivo);
        rotbar.add(menuAjuda);
        cadastroProduto.setJMenuBar(rotbar);
        cadastroProduto.add(painelesquerdo,BorderLayout.WEST);
        cadastroProduto.setVisible(true);
        cadastroProduto.add(painelCentralexterno);

    }
}
