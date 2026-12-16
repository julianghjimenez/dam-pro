package arcade.modelo;

import java.util.Objects;

/**
 * Nave del jugador en ASTRO PIXEL.
 *
 * @author julianghjimenez
 * @version 1.0.0
 */
public class Nave {


    public static final int MAX_VIDAS = 9; //MAYUSCULAS_MAYUSCULA
    private String nombre;
    private int vidas;
    private Arma arma;   // composición: la nave TIENE UN arma
    private Propulsor[] propulsores = new Propulsor[4];



    /**
     * Crea una nave.
     *
     * @param nombre nombre de la nave; no puede quedar en blanco
     * @param iVidas  vidas iniciales, entre 1 y MAX_VIDAS
     * @param arma   arma inicial; no puede ser null
     * @throws IllegalArgumentException si el nombre o las vidas no son válidos
     * @throws NullPointerException     si el arma es null
     */
    public Nave(String nombre, int iVidas, Arma arma) {
        this.nombre = validarNombre(nombre);
        vidas = validarVida(iVidas);
        this.arma = Objects.requireNonNull(arma, "la nave necesita un arma");
    }

    /**
     * Constructor de la nave con todas las propiedades
     * @param sNombre String nombre de la nave
     * @param iVidas int numero de vidas de la nave
     * @param arma Arma que es el Arma de la nave
     * @param propulsores Array de Propulsor de la nave
     */
    public Nave(String sNombre, int iVidas, Arma arma, Propulsor[] propulsores) {
        this.nombre = nombre;
        this.vidas = vidas;
        this.arma = arma;
        this.propulsores = propulsores;
    }

    /**
     * Comprueba un número de vidas sin necesitar ninguna nave (método estático).
     *
     * @param iVidas número de vidas que se quiere comprobar
     * @return true si está entre 1 y MAX_VIDAS, ambos incluidos
     */
    public static boolean vidasValidas(int iVidas) {
        // Son lo mismo:

        /*if (!(iVidas >= 1 && iVidas <= MAX_VIDAS)) {
            return false;
        }*/
        validarVida(iVidas);
        return true;
    }

    /**
     * Devuelve el nombre de la nave.
     *
     * @return el nombre de la nave
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Cambia el nombre de la nave.
     *
     * @param nombre nuevo nombre; no puede ser null ni quedar en blanco
     * @throws IllegalArgumentException si el nombre está en blanco
     */
    public void setNombre(String nombre) {
        this.nombre = validarNombre(nombre);
    }

    /** Validación compartida por el constructor y el setter. */
    private static String validarNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("el nombre no puede quedar en blanco");
        }
        return nombre.trim();
    }

    private static int validarVida(int iVidas){
        if (iVidas < 1 || iVidas > MAX_VIDAS){
            throw new IllegalArgumentException("vidas erroneas");
        }
        return iVidas;
    }

    /**
     * Devuelve las vidas que le quedan.
     *
     * @return las vidas que le quedan
     */
    public int getVidas() {
        return vidas;
    }

    /**
     * Setter que modifica las vidas de la nave
     * @param iVidas
     */
    public void setVidas(int iVidas){
        if (iVidas < 1 || iVidas > MAX_VIDAS) {
            throw  new IllegalArgumentException("El numero de vidas es erroneo");
        }
        this.vidas = iVidas;
    }
    /**
     * Devuelve el arma actual.
     *
     * @return el arma actual
     */
    public Arma getArma() {
        return arma;
    }

    /**
     * Funcion que resta una vida. Las vidas siempre seran >= 0.
     */
    public void recibirImpacto() {
        if (vidas < 1){
            return;
        }
        vidas--;
    }

    /**
     * Devuelve true cuando a la nave no le quedan vidas.
     *
     * @return true cuando a la nave no le quedan vidas
     */
    public boolean isDestruida() {
        if (vidas != 0){
            return false;
        }
        return true;
    }

    /**
     * Dispara con el arma actual.
     *
     * @return el texto del disparo, por ejemplo "Rayo dispara: LASER (10 de impacto)"
     * @throws IllegalStateException si la nave está destruida
     */
    public String disparar() {
        if (isDestruida()){
            throw new IllegalStateException("Una nave destruida no puede disparar");
        }
        return getNombre()+ " dispara: "+ getArma();
    }

    /**
     * Sustituye el arma actual.
     *
     * @param nueva arma nueva; no puede ser null
     * @throws NullPointerException si el arma es null
     */
    public void cambiarArma(Arma nueva) {
        this.arma = Objects.requireNonNull(nueva, "la nave necesita un arma");
    }

    /**
     * Devuelve nombre, vidas y arma, por ejemplo "Rayo | vidas: 3 | arma: LASER (10 de impacto)".
     *
     * @return nombre, vidas y arma, por ejemplo "Rayo | vidas: 3 | arma: LASER (10 de impacto)"
     */
    @Override
    public String toString() {
        return getNombre() + " | vidas: "+getVidas() + " | arma: "+getArma();
    }

    /**
     * Dos naves son iguales si tienen el mismo nombre.
     *
     * @param otro objeto con el que se compara
     * @return true si es una nave con el mismo nombre
     */
    @Override
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;
        }
        if (!(otro instanceof Nave nave)) {
            return false;
        }
        return nombre.equals(nave.nombre);
    }

    /**
     * Devuelve código hash coherente con equals.
     *
     * @return código hash coherente con equals
     */
    @Override
    public int hashCode() {
        return Objects.hash(nombre);
    }

    /**
     * Funcion que calcula la velocidad de la nave
     * @return int con la velocidad actual de la nave
     */
    public int velocidad(){
        int resultado = 0;
        for (Propulsor propulsor : propulsores) {
            resultado = resultado + propulsor.getVelocidad();
        }
        return resultado;
    }

    /**
     * Funcion que apaga un propulsor de la nave
     * @param iNumeroPropulsor int que indica el propulsor que deseamos apagar
     * @return boolean true/false se ha sido posible apagar
     */
    public boolean apagarPropulsor(int iNumeroPropulsor){
        if (iNumeroPropulsor < 0 || iNumeroPropulsor >= propulsores.length) {
            throw  new IllegalStateException("El propulsor indicado es incorrecto");
        }
        propulsores[iNumeroPropulsor].setVelocidad(0);
        return true;
    }

    protected void setPropulsores(Propulsor[] propulsores) {
        if (propulsores == null ){
            throw new IllegalStateException("Los propulsores no pueden ser nulos");
        }
        for (int i = 0; i < propulsores.length; i++) {
            Propulsor propulsor = propulsores[i];
            if (propulsor == null) {
                throw new IllegalStateException("El propulsor es nulo");
            }
        }
    }
}
