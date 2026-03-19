/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package actiontest;

//Javax Bioblethek wird importiert 
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 *
 * @author Arbeit_hk
 */
// Klasse View erbt JFrame 
public class View extends JFrame{
    
    //Die Komponenten JButton und JTextField werden als Variablen deklriert
    private JButton klicki;
    private JTextField texti;
    
    // Konstruktor der Klasse View werd mit der Parameter erstellt
    public View(String buttonText){
        
        // Panel wird erstellt 
        JPanel myPanel=new JPanel();
        
        // Die Komponenten werden neu erstellt und ein wert zugewesen
        klicki=new JButton(buttonText);
        texti=new JTextField("Irgendein Text");
        
        // Die Variablen merden zur JPanel eingefügt 
        myPanel.add(this.klicki);
        myPanel.add(this.texti);
        
        // myPanel wird zur Fenster beigefügt 
        this.add(myPanel);
        
        // Die einsteltungen des Fensters werden zum Fensters beigrfügt 
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(500,500);
        this.setVisible(true);             
    }
    
    // Die methode get wird verwendet um den JButton zu zeigen  
    public JButton getMyButton(){
        return this.klicki;
    }
    
    // Die methode get wird verwendet um den MyTextField zu zeigen 
    public JTextField getMyJTextField(){
        return this.texti;
    }
}
