package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class NovaSenha {
    static void main(String[] args) {
        new NovaSenha();
    }
    public NovaSenha(){
        JFrame novaSenha =new JFrame("Trocar senha SafeLife");
        Dimension d = Toolkit.getDefaultToolkit().getScreenSize();
        novaSenha.setSize(500,700);
        novaSenha.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        novaSenha.setLayout(null);
        novaSenha.setLocationRelativeTo(null);
        novaSenha.getContentPane().setBackground(new Color(0,0,0,255));
        novaSenha.setVisible(true);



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
        painelInterno.setSize(400,400);

        JLabel h1=new JLabel("Trocar de senha");
        h1.setBackground(Color.BLACK);
        h1.setForeground(Color.WHITE);
        h1.setFont(new Font("Arial", Font.BOLD, 25));
        h1.setBounds(100, 40, 700, 30);

        JLabel tituloemail=new JLabel("E-mail");
        tituloemail.setBounds(40, 100, 700, 30);
        tituloemail.setBackground(Color.BLACK);
        tituloemail.setForeground(Color.WHITE);
        tituloemail.setFont(new Font("Arial", Font.BOLD, 15));

        JTextField inputEmail = new JTextField();
        inputEmail.setBounds(40,130,700,30);
        inputEmail.setSize(320,30);
        inputEmail.setBorder(null);

        JLabel tituloSenha=new JLabel("Senha");
        tituloSenha.setBounds(40, 170, 700, 30);
        tituloSenha.setBackground(Color.BLACK);
        tituloSenha.setForeground(Color.WHITE);
        tituloSenha.setFont(new Font("Arial", Font.BOLD, 15));

        JTextField inputSenha = new JTextField();
        inputSenha.setBounds(40,200,700,30);
        inputSenha.setSize(320,30);
        inputSenha.setBorder(null);

        JLabel tituloconfirmarSenha=new JLabel("Confirmar  Senha");
        tituloconfirmarSenha.setBounds(40, 240, 700, 30);
        tituloconfirmarSenha.setBackground(Color.BLACK);
        tituloconfirmarSenha.setForeground(Color.WHITE);
        tituloconfirmarSenha.setFont(new Font("Arial", Font.BOLD, 15));

        JTextField inputconfirmarSenha = new JTextField();
        inputconfirmarSenha.setBounds(40,270,700,30);
        inputconfirmarSenha.setSize(320,30);
        inputconfirmarSenha.setBorder(null);

        JLabel cadastrar =new JLabel("Cadastrar-se");
        cadastrar.setForeground(new Color(0,125,0,255));
        cadastrar.setFont(new Font("arial",Font.BOLD,15));
        cadastrar.setBounds(40,305,350,30);
        cadastrar.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);
                if (e.getButton()==1){
                    new CadastrarGestor();
                    novaSenha.dispose();
                }

            }
        });

        JLabel login =new JLabel("Login");
        login.setForeground(new Color(0,125,0,255));
        login.setFont(new Font("arial",Font.BOLD,15));
        login.setBounds(320,305,350,30);
        login.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);
                if (e.getButton()==1){
                    new Login();
                    novaSenha.dispose();
                }

            }
        });

        JButton enviar=new JButton("Trocar Senha");
        enviar.setForeground(Color.white);
        enviar.setBackground(Color.red);
        enviar.setBounds(40,334,700,30);
        enviar.setSize(320,40);
        enviar.addActionListener(c->{


        });novaSenha.add(logo);
        novaSenha.add(painelInterno);

        painelInterno.add(h1);
        painelInterno.add(tituloemail);
        painelInterno.add(inputEmail);
        painelInterno.add(tituloSenha);
        painelInterno.add(inputSenha);
        painelInterno.add(tituloconfirmarSenha);
        painelInterno.add(inputconfirmarSenha);
        painelInterno.add(enviar);
        painelInterno.add(login);
        painelInterno.add(cadastrar);

        Timer timer=new Timer(1000,e->{
            painelInterno.setLocation(novaSenha.getWidth()/2-200,novaSenha.getHeight()/2-200);
            logo.setLocation(novaSenha.getWidth()/2-250,painelInterno.getY()-100);
        });
        timer.start();
    }

}
