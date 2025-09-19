/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package mx.edu.itses.electricidad.aflda.componentesprincipales;

import java.awt.*;
import javax.swing.*;
public class ComponentesPrincipales extends JFrame {
    
    public ComponentesPrincipales(){
        setTitle("Ventana 1");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        setLayout(new BorderLayout());
        
        add(new JLabel("hola mundo"), BorderLayout.LINE_END);
        
        setVisible(true);
        
        
        
    
}

    public static void main(String[] args) {
        //Copiar los componentes del proyecto FFX a componentes principales
        
        SwingUtilities.invokeLater(()->{
            new ComponentesPrincipales();
        });
    }
}
