package juego.mision04;

import java.time.LocalDateTime;

public final class Portal {
    private Portal() {
    }

    public static boolean portalCerrado(LocalDateTime llegada, LocalDateTime inicioIncursion) {
        if ( llegada == null || inicioIncursion == null || llegada.isAfter(inicioIncursion)){
            throw new IllegalArgumentException();
        }
        LocalDateTime limiteApertura = inicioIncursion.minusHours(12);
        return llegada.isAfter(limiteApertura);

    }


}
