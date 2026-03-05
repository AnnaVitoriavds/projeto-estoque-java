import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TelaFuncionarios extends JFrame {

    JTable tabela;
    DefaultTableModel modelo;

    public TelaFuncionarios(){

        setTitle("Funcionários");
        setSize(500,300);
        setLocationRelativeTo(null);

        modelo = new DefaultTableModel();

        modelo.addColumn("Nome");
        modelo.addColumn("Cargo");
        modelo.addColumn("Salário");

        tabela = new JTable(modelo);

        carregarFuncionarios();

        JButton btnExcluir = new JButton("Excluir Funcionário");

        btnExcluir.addActionListener(e -> excluirFuncionario());

        setLayout(new BorderLayout());

        add(new JScrollPane(tabela), BorderLayout.CENTER);
        add(btnExcluir, BorderLayout.SOUTH);

    }

    public void carregarFuncionarios(){

        modelo.setRowCount(0);

        for(Funcionario f : BancoDados.funcionarios){

            modelo.addRow(new Object[]{
                    f.nome,
                    f.cargo,
                    f.salario
            });

        }

    }

    public void excluirFuncionario(){

        int linha = tabela.getSelectedRow();

        if(linha >= 0){

            BancoDados.funcionarios.remove(linha);

            carregarFuncionarios();

        }else{

            JOptionPane.showMessageDialog(null,"Selecione um funcionário");

        }

    }

}