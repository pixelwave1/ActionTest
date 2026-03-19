/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package actiontest;

/**
 *
 * @author Arbeit_hk
 */
public class ActionTest {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        View myView=new View("Drück mal!"); // Ein neues Objekt der Klasse View wird mit dem Namen des Buttons erstellt
        Controller myController=new Controller(myView); //Ein neues Objekt der Klasse Controller wird erstellt
    }    
}
