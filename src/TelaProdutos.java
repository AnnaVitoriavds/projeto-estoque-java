import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TelaProdutos extends JFrame {

    JTable tabela;
    DefaultTableModel modelo;

    public TelaProdutos(){

        setTitle("Produtos Cadastrados");
        setSize(550,350);
        setLocationRelativeTo(null);

        modelo = new DefaultTableModel();
        modelo.addColumn("Nome");
        modelo.addColumn("Preço");
        modelo.addColumn("Quantidade");
        modelo.addColumn("Alerta");

        tabela = new JTable(modelo);

        carregarProdutos();

        JButton btnExcluir = new JButton("Excluir Produto");

        btnExcluir.addActionListener(e -> excluirProduto());

        setLayout(new BorderLayout());

        add(new JScrollPane(tabela), BorderLayout.CENTER);
        add(btnExcluir, BorderLayout.SOUTH);
    }

    public void carregarProdutos(){

        modelo.setRowCount(0);

        for(Produto p : BancoDados.produtos){

            String alerta = "";

            if(p.quantidade <= 5){
                alerta = "⚠ Estoque baixo";
            }

            modelo.addRow(new Object[]{
                    p.nome,
                    p.preco,
                    p.quantidade,
                    alerta
            });

        }

    }

    public void excluirProduto(){

        int linha = tabela.getSelectedRow();

        if(linha >= 0){

            BancoDados.produtos.remove(linha);

            BancoDados.salvar();

            carregarProdutos();

        }else{

            JOptionPane.showMessageDialog(null,"Selecione um produto");

        }

    }
}