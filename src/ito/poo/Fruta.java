package ito.poo;

import java.util.ArrayList;
import java.util.Objects;

/*
 REGLAS DEL PROBLEMA:

 - El tiempo de cosecha debe estar entre 1 y 6.
 - La extensión del terreno debe ser entre 0.5 y un límite máximo (<=10).
 - La cantidad estimada debe estar entre 0.5 y 200.
 - El precio de venta debe ser mayor al costo de producción.
 - El precio solo puede estar entre 5% y 30% por encima del costo.
 - Se pueden agregar y eliminar periodos de cosecha.
*/

public class Fruta implements Comparable<Fruta> {

    private String nombre;
    private float extensionDelTerreno;
    private float limiteTerreno;
    private ArrayList<PeriodosFruta> periodosDeProduccion;

    public Fruta(String nombre, float extensionDelTerreno, float limiteTerreno) {

        if (limiteTerreno > 10) {
            throw new IllegalArgumentException("El límite no puede ser mayor a 10");
        }

        if (extensionDelTerreno < 0.5 || extensionDelTerreno > limiteTerreno) {
            throw new IllegalArgumentException("Extensión inválida");
        }

        this.nombre = nombre;
        this.extensionDelTerreno = extensionDelTerreno;
        this.limiteTerreno = limiteTerreno;
        this.periodosDeProduccion = new ArrayList<>();
    }

    public void addPeriodo(PeriodosFruta periodo) {
        if (periodo == null) {
            throw new IllegalArgumentException("Periodo inválido");
        }
        periodosDeProduccion.add(periodo);
    }

    public void removePeriodo(PeriodosFruta periodo) {
        periodosDeProduccion.remove(periodo);
    }

    public PeriodosFruta getPeriodo(int i) {
        if (i < 0 || i >= periodosDeProduccion.size()) {
            throw new IndexOutOfBoundsException("Índice inválido");
        }
        return periodosDeProduccion.get(i);
    }

    public String getNombre() {
        return nombre;
    }

    public float getHectareas() {
        return extensionDelTerreno;
    }

    public ArrayList<PeriodosFruta> getPeriodos() {
        return periodosDeProduccion;
    }

    @Override
    public int compareTo(Fruta o) {
        return this.nombre.compareToIgnoreCase(o.nombre);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Fruta)) return false;
        Fruta fruta = (Fruta) obj;
        return Objects.equals(nombre, fruta.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre);
    }

    @Override
    public String toString() {
        return "Fruta{" +
                "nombre='" + nombre + '\'' +
                ", hectareas=" + extensionDelTerreno +
                ", periodos=" + periodosDeProduccion +
                '}';
    }
}