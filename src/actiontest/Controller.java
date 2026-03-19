/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package actiontest;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;

/**
 *
 * @author Arbeit_hk
 */
public class Controller implements ActionListener {

    private View myView;
    //Konstruktor der Klasse Controller  
    public Controller(View myView) {
        this.myView = myView;
        this.myView.getMyButton().addActionListener(this);
        this.myView.getMyJTextField().addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton klicked = (JButton) e.getSource();
        if (e.getSource().equals(klicked)) {
            this.myView.getMyJTextField().setText("Drückerchen");
        }
    }
}
