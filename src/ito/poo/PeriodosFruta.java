package ito.poo;
public class PeriodosFruta {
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
    public String toString() {
        return "Periodo de Cosecha {" +
                "tiempoDeCosecha=" + tiempoDeCosecha +
                ", cantidadEstimada=" + cantidadEstimada +
                ", costoDeProduccion=" + costoDeProduccion +
                '}';
    }


}
