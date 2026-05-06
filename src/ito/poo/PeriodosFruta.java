package ito.poo;

import java.util.Objects;
import java.util.Comparator;

public class PeriodosFruta implements Comparable<PeriodosFruta> {

    private int tiempoDeCosecha;
    private float cantidadEstimada;
    private float costoDeProduccion;
    private float precioVenta;

    public PeriodosFruta(int tiempoDeCosecha, float cantidadEstimada,
                         float costoDeProduccion, float porcentajeGanancia) {

        // VALIDACIONES

        if (tiempoDeCosecha < 1 || tiempoDeCosecha > 6) {
            throw new IllegalArgumentException("Tiempo de cosecha inválido (1-6)");
        }

        if (cantidadEstimada < 0.5 || cantidadEstimada > 200) {
            throw new IllegalArgumentException("Cantidad estimada inválida");
        }

        if (porcentajeGanancia < 0.05 || porcentajeGanancia > 0.30) {
            throw new IllegalArgumentException("Ganancia debe ser entre 5% y 30%");
        }

        this.tiempoDeCosecha = tiempoDeCosecha;
        this.cantidadEstimada = cantidadEstimada;
        this.costoDeProduccion = costoDeProduccion;

        this.precioVenta = costoDeProduccion * (1 + porcentajeGanancia);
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

    public float getPrecioVenta() {
        return precioVenta;
    }

    public float calculateCostoTotal(float hectareas) {
        return cantidadEstimada * hectareas * costoDeProduccion;
    }

    public float calculateGananciaEstimada(float hectareas) {
        float ingreso = cantidadEstimada * hectareas * precioVenta;
        float costo = calculateCostoTotal(hectareas);
        return ingreso - costo;
    }

    @Override
    public int compareTo(PeriodosFruta o) {
        return Integer.compare(this.tiempoDeCosecha, o.tiempoDeCosecha);
    }

    public static Comparator<PeriodosFruta> POR_CANTIDAD =
            (p1, p2) -> Float.compare(p1.cantidadEstimada, p2.cantidadEstimada);

    public static Comparator<PeriodosFruta> POR_COSTO =
            (p1, p2) -> Float.compare(p1.costoDeProduccion, p2.costoDeProduccion);

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof PeriodosFruta)) return false;
        PeriodosFruta p = (PeriodosFruta) obj;
        return tiempoDeCosecha == p.tiempoDeCosecha;
    }

    @Override
    public int hashCode() {
        return Objects.hash(tiempoDeCosecha);
    }

    @Override
    public String toString() {
        return "Periodo{" +
                "tiempo=" + tiempoDeCosecha +
                ", cantidad=" + cantidadEstimada +
                ", costo=" + costoDeProduccion +
                ", precioVenta=" + precioVenta +
                '}';
    }
}