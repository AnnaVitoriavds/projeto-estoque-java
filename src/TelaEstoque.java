import javax.swing.*;
import java.awt.*;

public class TelaEstoque extends JFrame {

    public TelaEstoque() {

        setTitle("Sistema de Estoque - Mercado");
        setSize(800,500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // PAINEL MENU
        JPanel menu = new JPanel();
        menu.setLayout(new GridLayout(6,1,10,10));
        menu.setBackground(new Color(30,30,30));
        menu.setPreferredSize(new Dimension(200,0));

        JButton btnCadastrar = new JButton("Cadastrar Produto");
        JButton btnProdutos = new JButton("Ver Produtos");
        JButton btnRelatorio = new JButton("Relatório");
        JButton btnDashboard = new JButton("Dashboard");
        JButton btnSair = new JButton("Sair");

        estilizarBotao(btnCadastrar);
        estilizarBotao(btnProdutos);
        estilizarBotao(btnRelatorio);
        estilizarBotao(btnDashboard);
        estilizarBotao(btnSair);

        btnSair.setBackground(new Color(200,60,60));

        menu.add(btnCadastrar);
        menu.add(btnProdutos);
        menu.add(btnRelatorio);
        menu.add(btnDashboard);
        menu.add(btnSair);

        add(menu, BorderLayout.WEST);

        // PAINEL CENTRAL
        JPanel painelCentro = new JPanel();
        painelCentro.setLayout(new BorderLayout());
        painelCentro.setBackground(Color.WHITE);

        JLabel titulo = new JLabel("Sistema de Controle de Estoque", JLabel.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 28));
        titulo.setForeground(new Color(70,130,180));

        JLabel subtitulo = new JLabel("Gerencie os produtos do mercado", JLabel.CENTER);
        subtitulo.setFont(new Font("Arial", Font.PLAIN, 16));

        painelCentro.add(titulo, BorderLayout.CENTER);
        painelCentro.add(subtitulo, BorderLayout.SOUTH);

        add(painelCentro, BorderLayout.CENTER);

        // EVENTOS DOS BOTÕES

        btnCadastrar.addActionListener(e -> {
            new TelaCadastro().setVisible(true);
        });

        btnProdutos.addActionListener(e -> {
            new TelaProdutos().setVisible(true);
        });

        btnRelatorio.addActionListener(e -> {
            new TelaRelatorio().setVisible(true);
        });

        btnDashboard.addActionListener(e -> {
            new TelaDashboard().setVisible(true);
        });

        btnSair.addActionListener(e -> {
            System.exit(0);
        });
    }

    // MÉTODO PARA ESTILIZAR BOTÕES
    public void estilizarBotao(JButton botao){

        botao.setFocusPainted(false);
        botao.setForeground(Color.WHITE);
        botao.setBackground(new Color(70,130,180));
        botao.setFont(new Font("Arial", Font.BOLD,14));
    }
}