package juego.mision03;

/**
 * @author julianghjimenez
 * @version 1.0.0
 */
public final class Arena {
    private Arena() {
    }

    public static int contarRivalesEnRango(String niveles, int nivelMinimo, int nivelMaximo) {
        if (niveles == null || niveles.isBlank() ) {
            throw new IllegalArgumentException();
        }
        if (nivelMinimo > nivelMaximo) {
            throw new IllegalArgumentException();
        }
        int rivales = 0;
        //"-2, 3, 5, 9"
        niveles = niveles.replace("", ""); // "-2,3,5,9"
        String[] sArrayNivel = niveles.split(","); // |-2|3|5|9|
        for (int i = 0; i < sArrayNivel.length; i++) {
            if (sArrayNivel == null || sArrayNivel[i].isBlank()){
                throw new IllegalArgumentException();
            }
            int valor = Integer.parseInt(sArrayNivel[i]);
            if (valor >= nivelMinimo && valor <= nivelMaximo) {
                rivales++;
            }
        }
       return rivales;
    }

}
