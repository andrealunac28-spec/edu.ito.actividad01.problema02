package ito.poo;

import java.util.ArrayList;
import java.util.Objects;

public class Fruta implements Comparable<Fruta> {
    private String nombre;
    private float extensionDelTerreno;
    private ArrayList<PeriodosFruta> periodosDeProduccion;

    public Fruta(String nombre, float extensionDelTerreno) {
        this.nombre = nombre;
        this.extensionDelTerreno = extensionDelTerreno;
        this.periodosDeProduccion = new ArrayList<>();
    }

    public void addPeriodo(PeriodosFruta periodo) {
        periodosDeProduccion.add(periodo);
    }

    public void removePeriodo(PeriodosFruta periodo) {
        periodosDeProduccion.remove(periodo);
    }

    public PeriodosFruta getPeriodo(int i) {
        if (i >= 0 && i < periodosDeProduccion.size()) {
            return periodosDeProduccion.get(i);
        }
        return null;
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
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Fruta fruta = (Fruta) obj;
        return Objects.equals(nombre, fruta.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre);
    }

    @Override
    public int compareTo(Fruta o) {
        return this.nombre.compareToIgnoreCase(o.nombre);
    }

    @Override
    public String toString() {
        return "Fruta {" +
                "nombre='" + nombre + '\'' +
                ", hectareas=" + extensionDelTerreno +
                ", periodosDeProduccion=" + periodosDeProduccion +
                '}';
    }
}