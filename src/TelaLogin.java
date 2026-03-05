import javax.swing.*;
import java.awt.*;

public class TelaLogin extends JFrame {

    JTextField txtUsuario;
    JPasswordField txtSenha;

    public TelaLogin(){

        setTitle("Login - Sistema Mercado");
        setSize(420,320);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel painel = new JPanel();
        painel.setLayout(null);
        painel.setBackground(new Color(40,40,40));

        JLabel titulo = new JLabel("Sistema de Estoque");
        titulo.setBounds(100,20,250,30);
        titulo.setFont(new Font("Arial",Font.BOLD,22));
        titulo.setForeground(Color.WHITE);

        JLabel lblUsuario = new JLabel("Usuário");
        lblUsuario.setBounds(50,90,100,25);
        lblUsuario.setForeground(Color.WHITE);

        txtUsuario = new JTextField();
        txtUsuario.setBounds(140,90,200,25);

        JLabel lblSenha = new JLabel("Senha");
        lblSenha.setBounds(50,130,100,25);
        lblSenha.setForeground(Color.WHITE);

        txtSenha = new JPasswordField();
        txtSenha.setBounds(140,130,200,25);

        JButton btnLogin = new JButton("Entrar");
        btnLogin.setBounds(140,170,200,35);
        btnLogin.setBackground(new Color(70,130,180));
        btnLogin.setForeground(Color.WHITE);

        JButton btnEsqueci = new JButton("Esqueci a senha");
        btnEsqueci.setBounds(140,210,200,30);

        JButton btnCadastrar = new JButton("Criar usuário");
        btnCadastrar.setBounds(140,245,200,30);

        painel.add(titulo);
        painel.add(lblUsuario);
        painel.add(txtUsuario);
        painel.add(lblSenha);
        painel.add(txtSenha);
        painel.add(btnLogin);
        painel.add(btnEsqueci);
        painel.add(btnCadastrar);

        add(painel);

        btnLogin.addActionListener(e -> login());

        btnEsqueci.addActionListener(e -> recuperarSenha());

        btnCadastrar.addActionListener(e -> cadastrarUsuario());
    }

    public void login(){

        String usuario = txtUsuario.getText();
        String senha = new String(txtSenha.getPassword());

        for(Usuario u : BancoDados.usuarios){

            if(u.usuario.equals(usuario) && u.senha.equals(senha)){

                new TelaEstoque().setVisible(true);
                dispose();
                return;

            }
        }

        JOptionPane.showMessageDialog(null,"Usuário ou senha incorretos");
    }

    public void recuperarSenha(){

        String usuario = JOptionPane.showInputDialog("Digite seu usuário");

        for(Usuario u : BancoDados.usuarios){

            if(u.usuario.equals(usuario)){

                JOptionPane.showMessageDialog(null,"Sua senha é: "+u.senha);
                return;

            }
        }

        JOptionPane.showMessageDialog(null,"Usuário não encontrado");
    }

    public void cadastrarUsuario(){

        String usuario = JOptionPane.showInputDialog("Novo usuário");
        String senha = JOptionPane.showInputDialog("Nova senha");

        BancoDados.usuarios.add(new Usuario(usuario,senha));

        JOptionPane.showMessageDialog(null,"Usuário cadastrado com sucesso!");
    }
}