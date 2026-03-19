/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actiontest;

/**
 *
 * @author MahminoHas22
 */
import java.awt.Color;
import javax.swing.*;

public class AuszeitLabel extends JLabel {

    public AuszeitLabel(String teamnamen) {
        super(teamnamen, CENTER);//optional
        this.setOpaque(true);
        this.setBackground(Color.WHITE);
    }

    public void setAuszeit() {
        this.setBackground(Color.YELLOW);
    }
    

    public void endAuszeit() {
        this.setBackground(Color.WHITE);
    }
}
