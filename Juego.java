import javax.swing.JPanel;
import javax.swing.JOptionPane;
import javax.swing.Timer;
import javax.swing.ImageIcon;
import java.awt.Graphics;
import java.awt.Color;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.Random;
import java.io.File;
import javax.imageio.ImageIO;

//KeyListener para el teclado y ActionListener para el Timer
public class Juego extends JPanel implements KeyListener, ActionListener {
    
    //variables principales
    private Contenedor jugador;
    private Usuario usuarioActual;
    private ArrayList<Residuo> basuraCayendo; // Aqui guardo la basura que aparece en pantalla
    
    // El reloj que hace que el juego se mueva sin usar Threads complicados
    private Timer relojJuego; 
    
    //imágenes
    private Image fondoLimpio, fondoDeteriorado, fondoContaminado;
    private Image imgCorazon;

    public Juego() {
        // Inicializo mi jugador un poco mas abajo para que toque el piso
        jugador = new Contenedor(350, 460);
        usuarioActual = new Usuario("Jugador 1"); 
        basuraCayendo = new ArrayList<>();
        
        cargarMisImagenes();
        
        // Configuro el panel para que lea mi teclado
        addKeyListener(this);
        setFocusable(true);
        
        // Creo el reloj: cada 45 milisegundos va a ejecutar el metodo "actionPerformed"
        relojJuego = new Timer(45, this); 
        
        // Muestro las reglas antes de arrancar el reloj
        mostrarReglas();
    }

    // Metodo que hice para cargar los fondos sin que el programa se caiga si falta uno
    private void cargarMisImagenes() {
        try {
            fondoLimpio = ImageIO.read(new File("ParqueVerde.png"));
            fondoDeteriorado = ImageIO.read(new File("ParqueAmarillo.png"));
            fondoContaminado = ImageIO.read(new File("ParqueToxico.png"));
        } catch (Exception e) {
            System.out.println("Cuidado: Faltan las imágenes de los parques en la carpeta.");
        }
        imgCorazon = new ImageIcon("corazon.png").getImage();
    }

    // Método para explicarle al jugador cómo jugar
    private void mostrarReglas() {
        String mensaje = "¡Bienvenido a EcoTech!\n\n"
            + "Misión: Clasifica la basura para salvar el parque.\n\n"
            + "TECLA 1 (Verde): ORGÁNICO -> manzana, platano, pescado\n"
            + "TECLA 2 (Gris): RECICLABLE -> papel, botella, lata\n"
            + "TECLA 3 (Rojo): TECNOLÓGICO -> pilas, celular, laptop, foco\n\n"
            + "Usa las flechas del teclado '<' y '>' para moverte.\n"
            + "¡No dejes que la basura radiactiva toque el suelo!\n\n"
            + "¿Listo?";
            
        JOptionPane.showMessageDialog(this, mensaje, "Instrucciones", JOptionPane.INFORMATION_MESSAGE);
        
        // Cuando el jugador le da a "Aceptar", arranco el reloj para que caiga la basura
        relojJuego.start(); 
    }

    //Se repite automáticamente cada 30 milisegundos gracias al Timer
    @Override
    public void actionPerformed(ActionEvent e) {
        Random rand = new Random();
        
        // dificultad que sube un poco cuando gana puntos
        int dificultad = 2 + (usuarioActual.getPuntuacion() / 404); // Cada 404 puntos, sube la dificultad
        if (dificultad > 5) dificultad = 5; // Tope máximo para que no sea imposible

        // Probabilidad de que aparezca una basura nueva arriba en la pantalla
        if (rand.nextInt(300) < dificultad) { 
            int x = rand.nextInt(740); // Posición aleatoria a lo ancho
            
            // Antes de crear una nueva basura, verifico que no haya otra muy cerca para evitar montones de basura amontonada
            boolean espacioOcupado = false;
            for (Residuo r : basuraCayendo) {
                // Si hay una basura muy arriba (recién creada) y está muy cerca de la nueva 'x'
                if (r.getY() < 80 && Math.abs(r.getX() - x) < 60) {
                    espacioOcupado = true;
                    break; // Dejamos de buscar
                }
            }

            // Solo creamos la basura si el espacio estaba libre
            if (!espacioOcupado) {
                int tipo = rand.nextInt(3); // 0=Orgánico, 1=Reciclable, 2=Tecnológico

                if (tipo == 0) basuraCayendo.add(new ResiduoOrganico(x, 0, 2));
                else if (tipo == 1) basuraCayendo.add(new ResiduoReciclable(x, 0, 2));
                else basuraCayendo.add(new ResiduoTecnologico(x, 0, 2));
            }

        }

        // Reviso cada basura que está cayendo
        for (int i = 0; i < basuraCayendo.size(); i++) {
            Residuo r = basuraCayendo.get(i);
            r.moverse(); // La empujo hacia abajo

            // 1. Si la basura toca el fondo de la pantalla (el piso)
            if (r.getY() > 600) {
                if (r instanceof ResiduoTecnologico) {
                    usuarioActual.perderVida(); // Castigo grave por basura tóxica
                } else {
                    usuarioActual.reducirSalud(15);
                    usuarioActual.restarPuntos(10);
                }
                
                basuraCayendo.remove(i); // La borro de la pantalla
                i--; 
                continue; // Brincamos al siguiente residuo para no ejecutar el código de abajo
            }
            
            // 2. Si la basura choca con mi bote (Caja de colisión arreglada)
            else if (r.getY() + 45 >= jugador.getY() && 
                     r.getY() <= jugador.getY() + 60 && // FIX: Límite hacia abajo. ¡Adiós telequinesis!
                     r.getX() + 45 >= jugador.getX() && 
                     r.getX() <= jugador.getX() + 160) {
                
                // Verifico si el color del bote es el correcto para esta basura
                if (r.getTipoCorrecto() == jugador.getTipo()) {
                    // correcto. suma los puntos que vale la basura
                    usuarioActual.agregarPuntos(r.calcularImpactoAmbiental()); 
                } else {
                    // incorrecto. resta salud o vida dependiendo del tipo de basura
                    usuarioActual.reducirSalud(20); 
                }
                
                basuraCayendo.remove(i); // borra la basura
                i--; // ajustamos el indice
            }
        }

        // Si queda sin vidas, detiene el juego
        if (usuarioActual.getVidas() <= 0) {
            relojJuego.stop(); // Apaga el reloj
            String nombre = JOptionPane.showInputDialog(this, "¡Game Over! Puntos: " + usuarioActual.getPuntuacion() + "\nGuarda tu nombre:");
            if(nombre != null && !nombre.trim().isEmpty()) usuarioActual.setNombre(nombre);
            GestorArchivos.guardarPuntaje(usuarioActual); // Guarda en el txt
            System.exit(0); // Cierra la ventana
        }

        //redibujar todo en sus nuevas posiciones
        repaint();
    }

    //todo lo que se ve en la pantalla graficamente se controla desde este método
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        int vidas = usuarioActual.getVidas();
        
        //fondo dependiendo de cuántas vidas me quedan (si va perdiendo, se contamina)
        if (vidas >= 4 && fondoLimpio != null) g.drawImage(fondoLimpio, 0, 0, 800, 600, this);
        else if (vidas >= 2 && fondoDeteriorado != null) g.drawImage(fondoDeteriorado, 0, 0, 800, 600, this);
        else if (vidas >= 0 && fondoContaminado != null) g.drawImage(fondoContaminado, 0, 0, 800, 600, this);
        else {
            g.setColor(Color.DARK_GRAY); // Color de respaldo por si fallan las imágenes
            g.fillRect(0, 0, 800, 600);
        }

        // jugador y a toda la basura
        jugador.dibujar(g, this);
        for (Residuo r : basuraCayendo) r.dibujar(g, this);

        //INTERFAZ DE USUARIO
        // Cuadro de puntos
        g.setColor(Color.WHITE);
        g.fillRoundRect(15, 15, 120, 30, 10, 10); 
        g.setColor(Color.BLACK);
        g.drawRoundRect(15, 15, 120, 30, 10, 10);
        g.drawString("PUNTOS: " + usuarioActual.getPuntuacion(), 25, 35);

        // Barra de Salud del bote
        int salud = usuarioActual.getSalud();
        g.setColor(Color.DARK_GRAY); 
        g.fillRect(325, 20, 150, 20); // Fondo de la barra
        
        // Cambia el color de la barra si tiene poca vida
        if(salud > 50) g.setColor(Color.GREEN);
        else if(salud > 20) g.setColor(Color.YELLOW);
        else g.setColor(Color.RED);
        
        int saludActual = (int)((salud / 100.0) * 150);
        g.fillRect(325, 20, saludActual, 20); // Vida actual
        
        g.setColor(Color.WHITE); 
        g.drawRect(325, 20, 150, 20); // Borde
        
        // dibuja los corazones en la esquina derecha
        if (imgCorazon != null) {
            for (int i = 0; i < vidas; i++) {
                g.drawImage(imgCorazon, 750 - (i * 35), 15, 30, 30, this);
            }
        }
    }

    // los controles del teclado
    @Override public void keyPressed(KeyEvent e) {
        int t = e.getKeyCode();
        if (t == KeyEvent.VK_LEFT) jugador.mover(-30);  // Me muevo a la izquierda
        if (t == KeyEvent.VK_RIGHT) jugador.mover(30);  // Me muevo a la derecha
        
        // Cambia el color del bote con los números
        if (t == KeyEvent.VK_1) jugador.cambiarTipo(1);
        if (t == KeyEvent.VK_2) jugador.cambiarTipo(2);
        if (t == KeyEvent.VK_3) jugador.cambiarTipo(3);
    }
    
    // Estos métodos me los pide KeyListener pero no los uso
    @Override public void keyReleased(KeyEvent e) {}
    @Override public void keyTyped(KeyEvent e) {}
}