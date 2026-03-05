import javax.swing.*;
import java.awt.*;

public class TelaDashboard extends JFrame {

    public TelaDashboard(){

        setTitle("Dashboard");
        setSize(600,400);
        setLocationRelativeTo(null);

        JPanel painel = new JPanel();
        painel.setLayout(new GridLayout(4,1,20,20));
        painel.setBackground(Color.WHITE);

        JLabel produtos = new JLabel("Produtos cadastrados: " + BancoDados.produtos.size(), JLabel.CENTER);
        produtos.setFont(new Font("Arial",Font.BOLD,18));

        JLabel funcionarios = new JLabel("Funcionários cadastrados: " + BancoDados.funcionarios.size(), JLabel.CENTER);
        funcionarios.setFont(new Font("Arial",Font.BOLD,18));

        double valorTotal = 0;
        int estoqueBaixo = 0;

        for(Produto p : BancoDados.produtos){

            valorTotal += p.valorTotal();

            if(p.quantidade <= 5){
                estoqueBaixo++;
            }

        }

        JLabel valor = new JLabel("Valor total em estoque: R$ "+valorTotal, JLabel.CENTER);
        valor.setFont(new Font("Arial",Font.BOLD,18));

        JLabel alerta = new JLabel("⚠ Produtos com estoque baixo: "+estoqueBaixo, JLabel.CENTER);
        alerta.setFont(new Font("Arial",Font.BOLD,18));
        alerta.setForeground(Color.RED);

        painel.add(produtos);
        painel.add(funcionarios);
        painel.add(valor);
        painel.add(alerta);

        add(painel);
    }
}