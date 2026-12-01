package juego.mision01;

/**
 * @author julianghjimenez
 * @version 1.0.0
 */
public final class Botin {
    private Botin() {
    }

    /**
     * Funcion que realiza la suma del botin de elite
      * @param valoresBotin int array de los valores del botin
     * @param umbralRareza int umbral de rareza
     * @return long con la suma de los valores
     * @throws  IllegalArgumentException
     */
    public static long sumarBotinDeElite(int[] valoresBotin, int umbralRareza) {
        if (valoresBotin == null) {
            throw new IllegalArgumentException();
        }
        if (valoresBotin.length == 0){
            return 0L;
        }
        long resultado = 0L;
        for (int valor : valoresBotin) {
            if (valor > umbralRareza) {
             resultado += valor;
            }
        }
       return resultado;
    }

}
