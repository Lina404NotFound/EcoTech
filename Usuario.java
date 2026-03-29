public class Usuario {
    private String nombre;
    private int puntuacion;
    private int vidas;
    private int salud;

    public Usuario(String nombre) {
        this.nombre = nombre;
        this.puntuacion = 0;
        this.vidas = 5;       
        this.salud = 100;     
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public int getPuntuacion() { return puntuacion; }
    public void agregarPuntos(int puntos) { this.puntuacion += puntos; }
    public void restarPuntos(int puntos) {
        this.puntuacion -= puntos;
        // Evitamos que los puntos sean negativos
        if (this.puntuacion < 0) {
            this.puntuacion = 0;
        }
    }
    public int getVidas() { return vidas; }
    public void perderVida() { this.vidas--; }
    public int getSalud() { return salud; }
    
    public void reducirSalud(int cantidad) {
        this.salud -= cantidad;
        if (this.salud <= 0) {
            perderVida();
            this.salud = 100; 
        }
    }
}