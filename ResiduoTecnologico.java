import javax.swing.ImageIcon;
import java.awt.Color;
import java.awt.Graphics;
import javax.swing.JPanel;
import java.util.Random;

public class ResiduoTecnologico extends Residuo {
    public ResiduoTecnologico(int x, int y, int vel) {
        super(x, y, vel, 3);
        Random r = new Random();
        int op = r.nextInt(4); 
        
        if (op == 0) imagen = new ImageIcon("pilas.png").getImage();
        else if (op == 1) imagen = new ImageIcon("laptop.png").getImage();
        else if (op == 2) imagen = new ImageIcon("celular.png").getImage();
        else imagen = new ImageIcon("foco.png").getImage();
    }
    
    @Override public int calcularImpactoAmbiental() { return 50; } //da 50 puntos
    @Override public void moverse() { y += (velocidad + 1); } 

    @Override
    public void dibujar(Graphics g, JPanel panel) {
        g.setColor(new Color(57, 255, 20, 70)); 
        g.fillOval(x - 6, y - 6, 52, 52);     
        
        g.setColor(new Color(57, 255, 20, 140)); 
        g.fillOval(x - 2, y - 2, 52, 52);        
        
        super.dibujar(g, panel);
    }
}