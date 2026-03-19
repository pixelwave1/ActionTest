/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package actiontest;

/**
 *
 * @author
 */
import java.awt.GridLayout;
import javax.swing.*;

public class AuszeitFenster extends JFrame {

    private AuszeitButton[] buttons = new AuszeitButton[4];
    private AuszeitLabel[] label = new AuszeitLabel[2];

    public AuszeitFenster() {
        super("Anzeige Tafel");

        JPanel mainPanel = new JPanel(new GridLayout(3, 2));

        //JLabel fensterlabel = new JLabel("Team 1",SwingConstants.CENTER);
        //JLabel fensterlabel2 = new JLabel("Team 2",SwingConstants.CENTER);
        //mainPanel.add(fensterlabel);
        //mainPanel.add(fensterlabel2);
        for (int i = 0; i < label.length; i++) {
            label[i] = new AuszeitLabel("Team " + (i+1));
            mainPanel.add(label[i]);
        }
        for (int i = 0; i < buttons.length; i++) {
            buttons[i] = new AuszeitButton();
            mainPanel.add(buttons[i]);
        }

        this.add(mainPanel);
        this.setLocationRelativeTo(null);
        this.setSize(400, 300);
        this.setVisible(true);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public AuszeitButton[] getButtons() {
        return buttons;
    }

    public AuszeitLabel[] getLabels() {
        return label;
    }
}
