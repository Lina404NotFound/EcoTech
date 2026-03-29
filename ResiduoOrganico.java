import javax.swing.ImageIcon;
import java.util.Random;

public class ResiduoOrganico extends Residuo {
    public ResiduoOrganico(int x, int y, int vel) {
        super(x, y, vel, 1);
        Random r = new Random();
        int op = r.nextInt(3); // Elige entre 3 opciones
        
        if (op == 0) imagen = new ImageIcon("manzana.png").getImage();
        else if (op == 1) imagen = new ImageIcon("platano.png").getImage();
        else imagen = new ImageIcon("pescado.png").getImage();
    }
    
    @Override public int calcularImpactoAmbiental() { return 10; }
}