/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package actiontest;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 *
 * @author Arbeit_hk
 */
public class View extends JFrame{
    private JButton klicki;
    private JTextField texti;
    
    public View(String buttonText){
        JPanel myPanel=new JPanel();
        
        klicki=new JButton(buttonText);
        texti=new JTextField("Irgendein Text");
        
        myPanel.add(this.klicki);
        myPanel.add(this.texti);
        
        this.add(myPanel);
        
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(500,500);
        this.setVisible(true);             
    }
    
    public JButton getMyButton(){
        return this.klicki;
    }
    
    public JTextField getMyJTextField(){
        return this.texti;
    }
}
