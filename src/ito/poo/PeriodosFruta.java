package ito.poo;

import java.util.Objects;
import java.util.Comparator;

public class PeriodosFruta implements Comparable<PeriodosFruta> {

    private int tiempoDeCosecha;
    private float cantidadEstimada;
    private float costoDeProduccion;

    public PeriodosFruta(int tiempoDeCosecha, float cantidadEstimada, float costoDeProduccion) {
        this.tiempoDeCosecha = tiempoDeCosecha;
        this.cantidadEstimada = cantidadEstimada;
        this.costoDeProduccion = costoDeProduccion;
    }

    public int getTiempoDeCosecha() {
        return tiempoDeCosecha;
    }

    public float getCantidadEstimada() {
        return cantidadEstimada;
    }

    public float getCostoDeProduccion() {
        return costoDeProduccion;
    }

    public float calculatePrecioVenta() {
        return costoDeProduccion * 1.3f;
    }

    public float calculateCostoTotal(float hectareas) {
        return cantidadEstimada * hectareas * costoDeProduccion;
    }

    public float calculateGananciaEstimada(float hectareas) {
        float costoTotal = calculateCostoTotal(hectareas);
        float ingresoTotal = cantidadEstimada * hectareas * calculatePrecioVenta();
        return ingresoTotal - costoTotal;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        PeriodosFruta that = (PeriodosFruta) obj;
        return tiempoDeCosecha == that.tiempoDeCosecha;
    }

    @Override
    public int hashCode() {
        return Objects.hash(tiempoDeCosecha);
    }

    @Override
    public int compareTo(PeriodosFruta o) {
        return Integer.compare(this.tiempoDeCosecha, o.tiempoDeCosecha);
    }
    public static Comparator<PeriodosFruta> POR_CANTIDAD =
            new Comparator<PeriodosFruta>() {
                @Override
                public int compare(PeriodosFruta p1, PeriodosFruta p2) {
                    return Float.compare(p1.cantidadEstimada, p2.cantidadEstimada);
                }
            };
    public static Comparator<PeriodosFruta> POR_COSTO =
            (p1, p2) -> Float.compare(p1.costoDeProduccion, p2.costoDeProduccion);

    @Override
    public String toString() {
        return "Periodo de Cosecha {" +
                "tiempoDeCosecha=" + tiempoDeCosecha +
                ", cantidadEstimada=" + cantidadEstimada +
                ", costoDeProduccion=" + costoDeProduccion +
                '}';
    }
}