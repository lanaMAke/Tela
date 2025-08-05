import java.awt.*;
import javax.swing.*;
 
import java.awt.event.ActionEvent; // guarda as ações
import java.awt.event.ActionListener; // ação 


public class Poupex{
 
 public static void main( String [] args){

//janela
    JFrame frame = new Jframe("Poupex");
    frame.setSize(300,500);//tam altura, larg;
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

   


//Painel
    JPanel panel = new JPanel();
    panel.setSize(300,300);
    panel.setLayout(new GridBagLayout()); 
    GridBagConstraints posicao = GridBagConstraints();
    
    posicao.gridx = 0; //posicao x;
    posicao.gridy = 0; //posicao y;

    panel.add(new JLabel("Juros ao mês %:"), posicao);

    posicao.gridx = 1 
    posicao.gridy = 0

    panel.add(new JTextField(10), posicao);

    frame.add(panel);
    frame.setVisible(true);
 }
}