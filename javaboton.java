import javax.swing.*;  
import java.awt.event.*;  

public class javaboton {  
    public static void main(String[] args) {  

        JFrame ventana = new JFrame("Ejemplo de Botón");  
        ventana.setSize(300, 200);  
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  
        ventana.setLayout(null); 

        JButton boton = new JButton("Haz clic aquí");  
        boton.setBounds(80, 60, 140, 40); 

        boton.addActionListener(new ActionListener() {  
            public void actionPerformed(ActionEvent e) {  
                JOptionPane.showMessageDialog(ventana, "¡Has hecho clic en el botón!");  
            }  
        });  
  
        ventana.add(boton);  
  
        ventana.setVisible(true);  
    }  
}