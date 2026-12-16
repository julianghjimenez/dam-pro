package arcade.app;

import arcade.modelo.Arma;
import arcade.modelo.ArmaAsalto;
import arcade.modelo.NaveBlindada;

public class MisionJupiter {
    public static void main(String[] args) {

        Arma canion = new Arma("canion",5);
        int iBlindaje = 100;
        ArmaAsalto thor = new ArmaAsalto("THOR",100, 1000);
        NaveBlindada santaMaria = new NaveBlindada("Santa María", 7, canion, iBlindaje, thor);
        System.out.println("Velocidad de la nave blindada: "+santaMaria.getNombre()+": "+santaMaria.velocidad()+"km/h");
        System.out.println("Nave Blindada: "+santaMaria);
    }
}
