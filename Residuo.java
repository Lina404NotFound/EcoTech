import java.awt.Graphics;
import java.awt.Image;
import javax.swing.JPanel;

public abstract class Residuo implements Reciclable {
    protected int x, y, velocidad, tipoContenedorCorrecto;
    protected Image imagen; 

    public Residuo(int x, int y, int velocidad, int tipo) {
        this.x = x; this.y = y; this.velocidad = velocidad;
        this.tipoContenedorCorrecto = tipo;
    }

    public void moverse() { y += velocidad; }

    public void dibujar(Graphics g, JPanel panel) {
        if (imagen != null) {
            // Obtenemos las medidas reales de tu archivo de imagen
            int anchoOriginal = imagen.getWidth(panel);
            int altoOriginal = imagen.getHeight(panel);
            
            // Si la imagen cargó bien, calculamos el nuevo ancho para que no se deforme
            if (anchoOriginal > 0 && altoOriginal > 0) {
                // Fijamos el alto a 45 y calculamos el ancho proporcional
                int nuevoAncho = (anchoOriginal * 45) / altoOriginal;
                int xCentrado = x - ((nuevoAncho - 45) / 2); // Para centrar la imagen en 'x'
                g.drawImage(imagen, xCentrado, y, nuevoAncho, 45, panel);
            } else {
                // Por si acaso la imagen aún no termina de cargar en memoria
                g.drawImage(imagen, x, y, 45, 45, panel);
            }
        }
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public int getTipoCorrecto() { return tipoContenedorCorrecto; }
}