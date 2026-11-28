package view;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Formatter;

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
            new HomeProduto();
            cadastroProduto.dispose();
        });
        produto.add(telasProdutos);

        JMenuItem pedirResEstoque = new JMenuItem("Pedir re-estoque");
        pedirResEstoque.addActionListener(e->{
            new ReEstoque();
            cadastroProduto.dispose();
        });
        produto.add(pedirResEstoque);

        JLabel perfil = new JLabel("Perfil");
        perfil.setBorder(BorderFactory.createEmptyBorder(10,20,0,0));
        perfil.setForeground(new Color(255,255,255,255));
        perfil.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getButton()==1){

                    System.out.println("adicionar logica depois");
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
            new HomeCliente();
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
            new HomeRelatorio();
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
        inputcodsku.setBackground(Color.WHITE);
        inputcodsku.setFont(new Font("Arial", Font.PLAIN, 15));
        inputcodsku.setForeground(new Color(54, 54, 54));
        inputcodsku.setBorder(BorderFactory.createEmptyBorder(5, 12, 5, 12));
        inputcodsku.setPreferredSize(new Dimension(250, 30));
        panelcentralcentralsuperioresquerdo.add(inputcodsku,BorderLayout.CENTER);



        JPanel panelcentralcentralsuperiorcentral = new JPanel();
        panelcentralcentralsuperiorcentral.setBackground(new Color(53,53,53));
        panelcentralcentralsuperior.add(panelcentralcentralsuperiorcentral,BorderLayout.CENTER);
        panelcentralcentralsuperiorcentral.setLayout(new BorderLayout());




        JLabel nomeDoProduto=new JLabel("Nome do produto");
        panelcentralcentralsuperiorcentral.add(nomeDoProduto,BorderLayout.NORTH);
        nomeDoProduto.setForeground(Color.white);
        nomeDoProduto.setPreferredSize(new Dimension(200,20));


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
        inputnomeDoProduto.setBackground(Color.WHITE);
        inputnomeDoProduto.setFont(new Font("Arial", Font.PLAIN, 15));
        inputnomeDoProduto.setForeground(new Color(54, 54, 54));
        inputnomeDoProduto.setBorder(BorderFactory.createEmptyBorder(5, 12, 5, 12));
        panelcentralcentralsuperiorcentral.add(inputnomeDoProduto,BorderLayout.CENTER);

        JPanel panelcentralcentralcentral =new JPanel();
        panelcentralcentralcentral.setLayout(new BorderLayout(20,20));
        panelcentralcentralcentral.setBorder(BorderFactory.createEmptyBorder(10,0,10,0));
        panelcentralcentralcentral.setBackground(new Color(53,53,53));
        painelcentralcentral.add(panelcentralcentralcentral,BorderLayout.CENTER);


        JMenuBar panelcategoria =new JMenuBar();
        panelcategoria.setBackground(new Color(53,53,53));
        panelcategoria.setLayout(new BorderLayout());
        panelcategoria.setBorder(BorderFactory.createEmptyBorder(0,0,0,0));
        panelcentralcentralcentral.add(panelcategoria,BorderLayout.NORTH);

        JLabel textocategoria = new JLabel();
        textocategoria.setText("Selecione a Categoria");
        textocategoria.setForeground(Color.WHITE);
        panelcategoria.add(textocategoria,BorderLayout.NORTH);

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
        intensCategoria.setBackground(Color.WHITE);
        intensCategoria.setForeground(Color.BLACK);
        panelcategoria.add(intensCategoria,BorderLayout.CENTER);
       
        JMenuItem i = new JMenuItem("exemplo a");
        i.addActionListener(e->intensCategoria.setText(i.getText()));
        intensCategoria.add(i);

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
        inputdescricao.setBackground(Color.WHITE);
        inputdescricao.setFont(new Font("Arial", Font.PLAIN, 15));
        inputdescricao.setForeground(new Color(54, 54, 54));
        inputdescricao.setBorder(BorderFactory.createEmptyBorder(5, 12, 5, 12));
        inputdescricao.setPreferredSize(new Dimension(250, 200));
        paineldescricao.add(inputdescricao,BorderLayout.CENTER);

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
        inputEstoqueminimo.setBackground(Color.WHITE);
        inputEstoqueminimo.setFont(new Font("Arial", Font.PLAIN, 15));
        inputEstoqueminimo.setForeground(new Color(54, 54, 54));
        inputEstoqueminimo.setBorder(BorderFactory.createEmptyBorder(5, 12, 5, 12));
        inputEstoqueminimo.setPreferredSize(new Dimension(250, 30));
        duasopcioens.add(inputEstoqueminimo,BorderLayout.CENTER);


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
        inputquantidadeDeEstoque.setBackground(Color.WHITE);
        inputquantidadeDeEstoque.setFont(new Font("Arial", Font.PLAIN, 15));
        inputquantidadeDeEstoque.setForeground(new Color(54, 54, 54));
        inputquantidadeDeEstoque.setBorder(BorderFactory.createEmptyBorder(5, 12, 5, 12));
        inputquantidadeDeEstoque.setPreferredSize(new Dimension(250, 30));
        duasopcioens.add(inputquantidadeDeEstoque,BorderLayout.CENTER);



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
        cadastroProduto.setVisible(true);cadastroProduto.add(painelCentralexterno);

    }
}
