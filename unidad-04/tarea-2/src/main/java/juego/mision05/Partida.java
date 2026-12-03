package juego.mision05;

public final class Partida {
    private Partida() {
    }

    public static void main(String[] args) {

        Familiar familiar1 = new Familiar("Luna","cuervo");
        System.out.println(familiar1);
        Familiar familiar2 = new Familiar("Luna", "zorro");
        System.out.println(familiar2);
    }
}
