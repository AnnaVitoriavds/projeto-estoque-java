import javax.swing.*;
import java.awt.*;

public class TelaRelatorio extends JFrame {

    public TelaRelatorio(){

        setTitle("Relatório do Estoque");
        setSize(400,250);
        setLocationRelativeTo(null);

        double total = 0;

        for(Produto p : BancoDados.produtos){
            total += p.valorTotal();
        }

        JLabel titulo = new JLabel("Valor total do estoque", JLabel.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD,20));

        JLabel valor = new JLabel("R$ " + total, JLabel.CENTER);
        valor.setFont(new Font("Arial", Font.BOLD,26));
        valor.setForeground(Color.BLUE);

        setLayout(new GridLayout(2,1));

        add(titulo);
        add(valor);
    }
}