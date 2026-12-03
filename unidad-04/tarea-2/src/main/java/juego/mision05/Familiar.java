package juego.mision05;

import java.util.Objects;

public class Familiar {
    // TODO: Declara los atributos indicados en el enunciado.

    private final String nombre;
    private String especie;

    public Familiar(String nombre, String especie) {
        if (nombre == null ||nombre.isBlank() ||  especie == null ||  especie.isBlank() ) {
            throw new IllegalArgumentException();
        }
        this.nombre = nombre;
        this.especie = especie;

    }

    public void mostrarFicha() {

        System.out.println(getNombre()+ " | "+ "especie: "+especie);
    }

    public String getNombre() {
        return nombre;
    }


    public void setEspecie(String especie) {
        this.especie = especie;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Familiar familiar = (Familiar) o;
        return Objects.equals(nombre, familiar.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre);
    }

    @Override
    public String toString() {
        return nombre + " | especie: " + especie;
    }


}
