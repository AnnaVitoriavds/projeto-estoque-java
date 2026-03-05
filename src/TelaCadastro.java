import javax.swing.*;
import java.awt.*;

public class TelaCadastro extends JFrame {

    JTextField txtNome;
    JTextField txtPreco;
    JTextField txtQuantidade;
    JComboBox<String> categoria;

    public TelaCadastro() {

        setTitle("Cadastro de Produto");
        setSize(450,360);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel painel = new JPanel();
        painel.setLayout(null);
        painel.setBackground(new Color(245,245,245));

        JLabel titulo = new JLabel("Cadastrar Produto");
        titulo.setFont(new Font("Arial", Font.BOLD, 22));
        titulo.setBounds(120,10,220,30);

        JLabel lblNome = new JLabel("Nome:");
        lblNome.setBounds(40,60,100,25);

        txtNome = new JTextField();
        txtNome.setBounds(140,60,220,25);

        JLabel lblPreco = new JLabel("Preço:");
        lblPreco.setBounds(40,100,100,25);

        txtPreco = new JTextField();
        txtPreco.setBounds(140,100,220,25);

        JLabel lblQuantidade = new JLabel("Quantidade:");
        lblQuantidade.setBounds(40,140,100,25);

        txtQuantidade = new JTextField();
        txtQuantidade.setBounds(140,140,220,25);

        JLabel lblCategoria = new JLabel("Categoria:");
        lblCategoria.setBounds(40,180,100,25);

        categoria = new JComboBox<>();

        categoria.addItem("Frutas");
        categoria.addItem("Alimentos");
        categoria.addItem("Bebidas");
        categoria.addItem("Limpeza");
        categoria.addItem("Higiene");
        categoria.addItem("Outros");

        categoria.setBounds(140,180,220,25);

        JButton btnSalvar = new JButton("Salvar");
        btnSalvar.setBounds(90,240,110,35);
        btnSalvar.setBackground(new Color(70,130,180));
        btnSalvar.setForeground(Color.WHITE);

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setBounds(220,240,110,35);
        btnCancelar.setBackground(new Color(200,60,60));
        btnCancelar.setForeground(Color.WHITE);

        painel.add(titulo);
        painel.add(lblNome);
        painel.add(txtNome);
        painel.add(lblPreco);
        painel.add(txtPreco);
        painel.add(lblQuantidade);
        painel.add(txtQuantidade);
        painel.add(lblCategoria);
        painel.add(categoria);
        painel.add(btnSalvar);
        painel.add(btnCancelar);

        add(painel);

        // BOTÃO SALVAR
        btnSalvar.addActionListener(e -> {

            try {

                String nome = txtNome.getText();
                double preco = Double.parseDouble(txtPreco.getText());
                int quantidade = Integer.parseInt(txtQuantidade.getText());
                String cat = categoria.getSelectedItem().toString();

                Produto p = new Produto(nome, preco, quantidade, cat);

                BancoDados.produtos.add(p);

                // SALVAR NO ARQUIVO
                BancoDados.salvar();

                JOptionPane.showMessageDialog(null,
                        "Produto cadastrado com sucesso!");

                txtNome.setText("");
                txtPreco.setText("");
                txtQuantidade.setText("");
                categoria.setSelectedIndex(0);

            } catch(Exception erro){

                JOptionPane.showMessageDialog(null,
                        "Digite valores válidos!",
                        "Erro",
                        JOptionPane.ERROR_MESSAGE);

            }

        });

        btnCancelar.addActionListener(e -> dispose());
    }
}