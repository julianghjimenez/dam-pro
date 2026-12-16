package arcade.modelo;

import java.util.IllegalFormatCodePointException;

public class NaveBlindada extends Nave {
    public static final int BLINDAJE_MAXIMO = 100;
    public static final int BLINDAJE_MINIMO = 1;
    private int blindaje;
    private ArmaAsalto armaAsalto;

    /**
     * Crea una nave con blindaje.
     *
     * @param sNombre String nombre de la nave; no puede quedar en blanco
     * @param iVidas int vidas iniciales, entre 1 y MAX_VIDAS
     * @param arma   arma inicial; no puede ser null
     * @throws IllegalArgumentException si el nombre o las vidas no son válidos
     * @throws NullPointerException     si el arma es null
     */
    public NaveBlindada(String sNombre, int iVidas, Arma arma) {
        super(sNombre, iVidas, arma);
        this.blindaje = BLINDAJE_MAXIMO;
    }

    /**
     *  Constructor para la nave blindada
     * @param sNombre String nombre de la nave blindada
     * @param iVidas int vidas de la nave blindada
     * @param arma Arma de la nave blindada
     * @param iBlindaje int blindaje de la nave blindada
     * @param armaAsalto Arma de asalto de la nave blindada
     */
    public NaveBlindada(String sNombre, int iVidas, Arma arma, int iBlindaje, ArmaAsalto armaAsalto) {
        super(sNombre, iVidas, arma);
        this.blindaje = iBlindaje;
        this.armaAsalto = armaAsalto;
    }

    /**
     * Crea una nave con blindaje.
     *
     * @param sNombre String nombre de la nave; no puede quedar en blanco
     * @param iVidas int vidas iniciales, entre 1 y MAX_VIDAS
     * @param arma   arma inicial; no puede ser null
     * @param iBlindaje int indica el blindaje de la nave
     * @throws IllegalArgumentException si el nombre o las vidas no son válidos
     * @throws NullPointerException     si el arma es null
     */
    public NaveBlindada(String sNombre, int iVidas, Arma arma, int iBlindaje) {
        super(sNombre, iVidas, arma);
        setBlindaje(iBlindaje);
        this.blindaje = iBlindaje;
    }

    public int getBlindaje() {
        return blindaje;
    }

    public void setBlindaje(int iBlindaje) {
        if (iBlindaje < BLINDAJE_MINIMO || iBlindaje > BLINDAJE_MAXIMO) {
            throw new IllegalStateException("El blindaje es incorrecto");
        }
        this.blindaje = iBlindaje;
    }
    @Override
    public String toString() {
        return super.toString() + " | (Blindaje) "+ blindaje;
    }

}
