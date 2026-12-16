package arcade.modelo;

public class ArmaAsalto extends Arma{
    private static final int MAXIMO_ALCANCE = 1000;
    private int alcance;
    private static final int MINIMO_ALCANCE = 1;
    /**
     * Crea un arma.
     *
     * @param sNombre  nombre del arma, por ejemplo "LASER"
     * @param iImpacto danio que hace cada disparo; debe ser positivo
     * @param iAlcance int alcance del arma de asalto
     * @throws IllegalArgumentException si el impacto no es positivo
     * @throws NullPointerException     si el nombre es null
     */
    public ArmaAsalto(String sNombre, int iImpacto,int iAlcance) {
        super(sNombre, iImpacto);
        setAlcance(iAlcance);
    }

    public int getAlcance() {
        return alcance;

    }

    public void setAlcance(int iAlcance) {
        if (iAlcance > MAXIMO_ALCANCE || iAlcance < MINIMO_ALCANCE ) {
            throw new IllegalStateException("Alcance no valido");
        }
        this.alcance = iAlcance;
    }

    @Override
    public String toString() {
        return "Arma de asalto: "+ super.toString()+ " alcance: "+alcance;
    }
}
