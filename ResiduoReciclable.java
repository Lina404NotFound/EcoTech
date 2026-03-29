import javax.swing.ImageIcon;
import java.util.Random;

public class ResiduoReciclable extends Residuo {
    public ResiduoReciclable(int x, int y, int vel) {
        super(x, y, vel, 2);
        Random r = new Random();
        int op = r.nextInt(3); // Elige entre 3 opciones
        
        if (op == 0) imagen = new ImageIcon("papel.png").getImage();
        else if (op == 1) imagen = new ImageIcon("botella.png").getImage();
        else imagen = new ImageIcon("lata.png").getImage();
    }
    
    @Override public int calcularImpactoAmbiental() { return 15; }
}