package arcade.modelo;

/**
 * Clase propulsor de la nave
 * @author julianghjimenez
 * @version 1.0.0
 */
public class Propulsor {

    private final static int VELOCIDAD_MAXIMA = 1500;
    private int velocidad;

    /**
     * Constructor por defecto
     */
    public Propulsor(){
        this.velocidad = 0;
    }

    public int getVelocidad() {
        return velocidad;
    }

    public void setVelocidad(int velocidad) {
       if (velocidad < 0) {
           throw new IllegalStateException();
       }
        this.velocidad = velocidad;
    }
}
