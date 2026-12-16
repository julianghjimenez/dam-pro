package arcade.app;

import arcade.modelo.Arma;
import arcade.modelo.NaveBlindada;

public class MisionSaturno {
    public static void main(String[] args) {

        NaveBlindada titan = new NaveBlindada("TITAN",8,
                new Arma("Martillo", 5), 99);
        System.out.println("Velocidad de titan: "+titan.velocidad()+"km/h");
        titan.apagarPropulsor(3);
        System.out.println("Velocidad sin propulsor: " + titan.velocidad()+"km/h");
        System.out.println(titan);
    }
}


