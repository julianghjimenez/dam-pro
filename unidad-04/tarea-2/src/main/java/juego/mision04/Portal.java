package juego.mision04;

import java.time.LocalDateTime;

public final class Portal {
    private Portal() {
    }

    public static boolean portalCerrado(LocalDateTime llegada, LocalDateTime inicioIncursion) {
        if (llegada.isAfter(inicioIncursion)){
            throw new IllegalArgumentException();
        }
        LocalDateTime lTiempoIntermedio;

        if (llegada == inicioIncursion) {
            return false;
        }

        return false;
    }


}
