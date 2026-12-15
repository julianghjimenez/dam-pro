package arcade.modelo;

/**
 * Clase propulsor de la nave
 * @author julianghjimenez
 * @version 1.0.0
 */
public class Propulsor {

    private final static int VELOCIDAD_MAXIMA = 1500;
    private int velocidad;
    private final static int VELOCIDAD_MINIMA = 0;

    /**
     * Constructor por defecto
     */
    public Propulsor(){
        this.velocidad = VELOCIDAD_MINIMA;
    }

    /**
     * Constructor con parametro de la clase
     * @param iVelocidad int velocidad del propulsor
     */
    public Propulsor(int iVelocidad){
        setVelocidad(iVelocidad);
    }

    public int getVelocidad() {
        return velocidad;
    }

    public void setVelocidad(int iVelocidad) {
        if (iVelocidad > VELOCIDAD_MAXIMA) {
            throw new IllegalStateException("El propulsor supera la velocidad maxima");
        }
        if (iVelocidad < VELOCIDAD_MINIMA) {
           throw new IllegalStateException("El propulsor tiene una velocidad menor que cero");
       }
        this.velocidad = iVelocidad;
    }
}
