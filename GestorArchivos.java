import java.io.FileWriter;
import java.io.IOException;

public class GestorArchivos {
    public static void guardarPuntaje(Usuario u) {
        try {
            FileWriter writer = new FileWriter("historial_puntajes.txt", true);
            writer.write("Jugador: " + u.getNombre() + " - Puntos: " + u.getPuntuacion() + "\n");
            writer.close();
        } catch (IOException e) {
            System.out.println("Error al guardar el archivo.");
        }
    }
}