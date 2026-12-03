package view;

import controller.Gestor;
import dao.GestorDAO;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;

public class CadastrarGestor {
    public static void main(String[] args){
        new CadastrarGestor();
    }
    public CadastrarGestor(){
        JFrame cadastroDaSafeLife =new JFrame("Cadastro Da SafeLife");
        Dimension d = Toolkit.getDefaultToolkit().getScreenSize();
        cadastroDaSafeLife.setSize(500,700);
        cadastroDaSafeLife.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        cadastroDaSafeLife.setLayout(null);
        cadastroDaSafeLife.setLocationRelativeTo(null);
        cadastroDaSafeLife.getContentPane().setBackground(new Color(0,0,0,255));
        cadastroDaSafeLife.setVisible(true);



        ImageIcon logo1 =new ImageIcon(new ImageIcon("src/imagem/logo.jpeg").getImage().getScaledInstance(400,300,5));
        JLabel logo = new JLabel(logo1);
        logo.setSize(500,100);


        JPanel painelInterno=new JPanel(){
            @Override
            protected void paintComponent(Graphics textura) {
                super.paintComponent(textura);
                Graphics2D text2=(Graphics2D) textura.create();
                text2.setColor(getBackground());
                text2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
                text2.fillRoundRect(0,0,getWidth(),getHeight(),30,30);
                text2.dispose();
            }
        };
        painelInterno.setBackground(new Color(50, 50, 50,255));
        painelInterno.setLayout(null);
        painelInterno.setOpaque(false);
        painelInterno.setSize(400,550);

        JLabel h1=new JLabel("Cadastrar a conta");
        h1.setBackground(Color.BLACK);
        h1.setForeground(Color.WHITE);
        h1.setFont(new Font("Arial", Font.BOLD, 25));
        h1.setBounds(80, 40, 700, 30);

        JLabel titulonome=new JLabel("Nome");
        titulonome.setBounds(40, 80, 700, 30);
        titulonome.setBackground(Color.BLACK);
        titulonome.setForeground(Color.WHITE);
        titulonome.setFont(new Font("Arial", Font.BOLD, 15));

        JTextField inputnome = new JTextField();
        inputnome.setBounds(40,110,700,30);
        inputnome.setSize(320,30);
        inputnome.setBorder(null);

        JLabel tituloemail=new JLabel("E-mail");
        tituloemail.setBounds(40, 140, 700, 30);
        tituloemail.setBackground(Color.BLACK);
        tituloemail.setForeground(Color.WHITE);
        tituloemail.setFont(new Font("Arial", Font.BOLD, 15));

        JTextField inputEmail = new JTextField();
        inputEmail.setBounds(40,170,700,30);
        inputEmail.setSize(320,30);
        inputEmail.setBorder(null);


        JLabel titulocpf=new JLabel("CPF");
        titulocpf.setBounds(40, 205, 700, 30);
        titulocpf.setBackground(Color.BLACK);
        titulocpf.setForeground(Color.WHITE);
        titulocpf.setFont(new Font("Arial", Font.BOLD, 15));

        JTextField inputcpf = new JTextField();
        inputcpf.setBounds(40,230,700,30);
        inputcpf.setSize(320,30);
        inputcpf.setBorder(null);

        JLabel titulotelefone=new JLabel("Telefone");
        titulotelefone.setBounds(40, 260, 700, 30);
        titulotelefone.setBackground(Color.BLACK);
        titulotelefone.setForeground(Color.WHITE);
        titulotelefone.setFont(new Font("Arial", Font.BOLD, 15));

        JTextField inputTelefone = new JTextField();
        inputTelefone.setBounds(40,290,700,30);
        inputTelefone.setSize(320,30);
        inputTelefone.setBorder(null);

        JLabel tituloSenha=new JLabel("Senha");
        tituloSenha.setBounds(40, 320, 700, 30);
        tituloSenha.setBackground(Color.BLACK);
        tituloSenha.setForeground(Color.WHITE);
        tituloSenha.setFont(new Font("Arial", Font.BOLD, 15));

        JTextField inputSenha = new JTextField();
        inputSenha.setBounds(40,350,700,30);
        inputSenha.setSize(320,30);
        inputSenha.setBorder(null);

        JLabel titulonovaSenha=new JLabel("confirmar Senha");
        titulonovaSenha.setBounds(40, 380, 700, 30);
        titulonovaSenha.setBackground(Color.BLACK);
        titulonovaSenha.setForeground(Color.WHITE);
        titulonovaSenha.setFont(new Font("Arial", Font.BOLD, 15));

        JTextField inputnovaSenha = new JTextField();
        inputnovaSenha.setBounds(40,410,700,30);
        inputnovaSenha.setSize(320,30);
        inputnovaSenha.setBorder(null);




        JLabel login =new JLabel("Login");

        login.setForeground(new Color(0,125,0,255));
        login.setFont(new Font("arial",Font.BOLD,15));
        login.setBounds(40,445,350,30);
        login.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);
                if (e.getButton()==1){
                    new Login();
                    cadastroDaSafeLife.dispose();
                }

            }
        });


        JLabel esqueciMinhaSenha =new JLabel("Esqueci minha senha");

        esqueciMinhaSenha.setForeground(new Color(0,125,0,255));
        esqueciMinhaSenha.setFont(new Font("arial",Font.BOLD,15));
        esqueciMinhaSenha.setBounds(200,445,350,30);
        esqueciMinhaSenha.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);
                if (e.getButton()==1){
                    new NovaSenha();
                    cadastroDaSafeLife.dispose();
                }

            }
        });
        painelInterno.add(esqueciMinhaSenha);
        JButton enviar=new JButton("Cadastro");
        enviar.setForeground(Color.white);
        enviar.setBackground(Color.red);
        enviar.setBounds(40,474,700,30);
        enviar.setSize(320,40);
        enviar.addActionListener(c->{
            if(!inputcpf.getText().trim().isEmpty()&&!inputEmail.getText().trim().isEmpty()&&!inputnome.getText().trim().isEmpty()&&!inputnovaSenha.getText().trim().isEmpty()&& !inputSenha.getText().trim().isEmpty()){
                if (inputSenha.getText().equals(inputnovaSenha.getText())){
                    Gestor gestor;
                    gestor = new Gestor();
                    gestor.criarGestor(inputnome.getText().trim(),inputTelefone.getText().trim(),inputcpf.getText().trim(),inputEmail.getText().trim(),inputSenha.getText().trim());
                    GestorDAO g = null;
                    try {
                        g = new GestorDAO();
                    } catch (SQLException e) {
                        throw new RuntimeException(e);
                    }
                    g.createGestor(gestor);
                }
                else {
                    JOptionPane.showMessageDialog(null, "As senhas não Estao iguais");

                }
            }else {
                JOptionPane.showMessageDialog(null,"Esta faltando um elemento");
            }

        });cadastroDaSafeLife.add(logo);
        cadastroDaSafeLife.add(painelInterno);

        painelInterno.add(h1);
        painelInterno.add(titulonome);
        painelInterno.add(inputnome);
        painelInterno.add(titulocpf);
        painelInterno.add(inputcpf);
        painelInterno.add(tituloemail);
        painelInterno.add(inputEmail);
        painelInterno.add(titulotelefone);
        painelInterno.add(inputTelefone);
        painelInterno.add(tituloSenha);
        painelInterno.add(inputSenha);
        painelInterno.add(titulonovaSenha);
        painelInterno.add(inputnovaSenha);
        painelInterno.add(enviar);
       painelInterno.add(login);

        Timer timer=new Timer(1000,e->{
            painelInterno.setLocation(cadastroDaSafeLife.getWidth()/2-200,cadastroDaSafeLife.getHeight()/2-250);
            logo.setLocation(cadastroDaSafeLife.getWidth()/2-250,painelInterno.getY()-100);
        });
        timer.start();
    }

}


