/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package project_penginapan;

/**
 *
 * @author yogif
 */
public class Project_penginapan {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
            try {
        com.formdev.flatlaf.FlatLightLaf.setup();
    } catch (Exception e) {
        e.printStackTrace();
    }

    java.awt.EventQueue.invokeLater(() -> {
        new form.FormLogin().setVisible(true);
    });
    }
    
}
