import javax.swing.JFrame;

public class ClasePrincipal {
    public static void main(String[] args) {
        JFrame ventana = new JFrame("Eco-Tech: Clasificando el Futuro");
        Juego panelJuego = new Juego();
        
        ventana.add(panelJuego);
        ventana.setSize(800, 600); 
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setResizable(false);
        ventana.setLocationRelativeTo(null); 
        ventana.setVisible(true); 
    }
}