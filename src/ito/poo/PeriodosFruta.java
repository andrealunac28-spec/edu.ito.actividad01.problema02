package ito.poo;
public class PeriodosFruta {
    private int tiempoDeCosecha;
    private int cantidadEstimada;
    private float costoDeProduccion;
    private float precioDeVenta;

    public PeriodosFruta(int tiempoDeCosecha, int cantidadEstimada, float costoDeProduccion, float precioDeVenta) {
        this.tiempoDeCosecha = tiempoDeCosecha;
        this.cantidadEstimada = cantidadEstimada;
        this.costoDeProduccion = costoDeProduccion;
        this.precioDeVenta = precioDeVenta;
    }

    public int getTiempoDeCosecha() {
        return tiempoDeCosecha;
    }

    public int getCantidadEstimada() {
        return cantidadEstimada;
    }

    public float getCostoDeProduccion() {
        return costoDeProduccion;
    }

    public float getPrecioDeVenta() {
        return precioDeVenta;
    }
    public float calculateCostoTotal(float hectareas) {
        return cantidadEstimada * hectareas * costoDeProduccion;
    }
    public float getGananciaEstimada(float hectareas) {
        // (precio - costo) por tonelada * (cantidad total cosechada)
        float costoTotal = calculateCostoTotal(hectareas);
        float ingresoTotal = cantidadEstimada * hectareas * precioDeVenta;
        return ingresoTotal - costoTotal;
    }
    @Override
    public String toString() {
        return "Periodo de Cosecha {" +
                "tiempoDeCosecha=" + tiempoDeCosecha +
                ", cantidadEstimada=" + cantidadEstimada +
                ", costoDeProduccion=" + costoDeProduccion +
                ", precioDeVenta=" + precioDeVenta +
                '}';
    }


}
