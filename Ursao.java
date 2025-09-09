package com.mycompany.ursao;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ursao extends JFrame {
    private JButton entrada;
    private JButton fechar;
   
    public Ursao(){  
        super("Exemplo com Caixa de Entrada");   
        entrada = new JButton("Caixa de Entrada");    
        fechar = new JButton("Fechar");       

        Container pane = this.getContentPane(); 
        pane.setLayout(null);  

        pane.add(entrada);   
        pane.add(fechar);

        entrada.setBounds(20,30,200,35);   
        fechar.setBounds(20,90,200,35);
       
        entrada.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent b){
                buttonEntradaActionPerformed(b);
            }                  
        });
       
        fechar.addActionListener (new ActionListener(){
             public void actionPerformed(ActionEvent b){
                buttonFecharActionPerformed(b);
            }
        });
       
        this.setSize(400,310);
        this.setContentPane(pane);
        this.setVisible(true);
    }
   
    private void buttonEntradaActionPerformed(ActionEvent b){
        String nome = JOptionPane.showInputDialog(this, 
                        "Digite seu nome:", 
                        "Entrada de Dados", 
                        JOptionPane.QUESTION_MESSAGE);
        if (nome != null && !nome.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                        "Olá, " + nome + "!", 
                        "Saudação", 
                        JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, 
                        "Nenhum nome informado.", 
                        "Aviso", 
                        JOptionPane.WARNING_MESSAGE);
        }
    }

    private void buttonFecharActionPerformed(ActionEvent b){
        int retorno = JOptionPane.showConfirmDialog(this,
                        "Deseja fechar o programa?",
                        "Fechar",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.QUESTION_MESSAGE);
       
        if (retorno == JOptionPane.YES_OPTION){
            System.exit(0);
        }
    }
           
    public static void main(String[] args) {
        new Ursao();  
    }            
}
