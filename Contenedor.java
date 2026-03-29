import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;
import java.io.File;
import javax.imageio.ImageIO;
import javax.swing.JPanel;

public class Contenedor {
    private int x, y;
    private int tipoActual; 
    private Image imgVerde, imgGris, imgRojo;

    public Contenedor(int x, int y) {
        this.x = x; 
        this.y = y; 
        this.tipoActual = 1; 
        
        // Usamos ImageIO. Si no encuentra la imagen la deja como "null".
        try {
            imgVerde = ImageIO.read(new File("ContenedorVerde.png"));
            imgGris = ImageIO.read(new File("ContenedorGris.png"));
            imgRojo = ImageIO.read(new File("ContenedorRojo.png"));
        } catch (Exception e) {
            System.out.println("Aviso: No se encontraron las imágenes de los botes.");
        }
    }

    public void mover(int dx) {
        x += dx;
        if (x < 0) x = 0;
        if (x > 680) x = 680; 
    }

    public void cambiarTipo(int nuevoTipo) { this.tipoActual = nuevoTipo; }
    public int getTipo() { return tipoActual; }
    public int getY() { return y; }
    public int getX() { return x; }

    public void dibujar(Graphics g, JPanel panel) {
        if (tipoActual == 1 && imgVerde != null) {
            g.drawImage(imgVerde, x, y, 160, 100, panel);
        } else if (tipoActual == 2 && imgGris != null) {
            g.drawImage(imgGris, x, y, 160, 100, panel);
        } else if (tipoActual == 3 && imgRojo != null) {
            g.drawImage(imgRojo, x - 7, y, 175, 100, panel);
        } else {
            // RESPALDO DE EMERGENCIA: Si no encuentra las fotos, dibuja cuadros de color
            if (tipoActual == 1) g.setColor(new Color(34, 139, 34)); // Verde bonito
            else if (tipoActual == 2) g.setColor(Color.GRAY);
            else g.setColor(new Color(220, 20, 60)); // Rojo bonito
            
            g.fillRoundRect(x, y, 160, 160, 15, 15); // Ahora con bordes redondeados
            g.setColor(Color.WHITE);
            g.drawString("TIPO " + tipoActual, x + 30, y + 55);
        }
    }
}