package arcade.app;

import arcade.modelo.Arma;
import arcade.modelo.NaveBlindada;

public class MisionSaturno {
    public static void main(String[] args) {

        NaveBlindada pluto = new NaveBlindada("Platon",8,
                new Arma("Martillo", 5), 99);
        System.out.println("Velocidad de pluto: "+pluto.velocidad()+"km/h");
        pluto.apagarPropulsor(3);
        System.out.println("Velocidad sin propulsor: " + pluto.velocidad()+"km/h");
        System.out.println(pluto);
    }
}


