import javax.swing.*;
import java.awt.*;

import java.awt.event.ActionEvent; // guarda as ações
import java.awt.event.ActionListener; // ação 


public class Poupex2 {
    public static void main(String[] args) {
        // Criar o frame principal
        JFrame frame = new JFrame("Simulador de Investimento");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 200);
        frame.setLocationRelativeTo(null); // Centraliza na tela

        // Criar o painel com GridBagLayout
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        GridBagConstraints posicao = new GridBagConstraints();
        posicao.insets = new Insets(5, 5, 5, 5); // Espaçamento entre os componentes

        // Linha 0 - Juros ao mês
        posicao.gridx = 0;
        posicao.gridy = 0;
        posicao.anchor = GridBagConstraints.LINE_END;
        panel.add(new JLabel("Juros ao mês %:"), posicao);

        posicao.gridx = 1;
        posicao.anchor = GridBagConstraints.LINE_START;
        panel.add(new JTextField(10), posicao);

        // Linha 1 - Número de anos
        posicao.gridx = 0;
        posicao.gridy = 1;
        posicao.anchor = GridBagConstraints.LINE_END;
        panel.add(new JLabel("Num. de anos:"), posicao);

        posicao.gridx = 1;
        posicao.anchor = GridBagConstraints.LINE_START;
        panel.add(new JTextField(10), posicao);

        // Linha 2 - Depósito mensal
        posicao.gridx = 0;
        posicao.gridy = 2;
        posicao.anchor = GridBagConstraints.LINE_END;
        panel.add(new JLabel("Depósito mensal R$:"), posicao);

        posicao.gridx = 1;
        posicao.anchor = GridBagConstraints.LINE_START;
        panel.add(new JTextField(10), posicao);

        // Adiciona o painel ao frame
        frame.add(panel);
        frame.setVisible(true);
    }
}
