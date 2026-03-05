import javax.swing.*;
import java.awt.*;

public class TelaCadastroFuncionario extends JFrame {

    JTextField campoNome;
    JTextField campoCargo;
    JTextField campoSalario;

    public TelaCadastroFuncionario(){

        setTitle("Cadastro de Funcionário");
        setSize(300,250);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4,2));

        add(new JLabel("Nome:"));
        campoNome = new JTextField();
        add(campoNome);

        add(new JLabel("Cargo:"));
        campoCargo = new JTextField();
        add(campoCargo);

        add(new JLabel("Salário:"));
        campoSalario = new JTextField();
        add(campoSalario);

        JButton btnSalvar = new JButton("Salvar");
        add(btnSalvar);

        btnSalvar.addActionListener(e -> salvarFuncionario());

    }

    public void salvarFuncionario(){

        String nome = campoNome.getText();
        String cargo = campoCargo.getText();
        double salario = Double.parseDouble(campoSalario.getText());

        Funcionario f = new Funcionario(nome, cargo, salario);

        BancoDados.funcionarios.add(f);

        JOptionPane.showMessageDialog(null,"Funcionário cadastrado!");

        dispose();

    }

}