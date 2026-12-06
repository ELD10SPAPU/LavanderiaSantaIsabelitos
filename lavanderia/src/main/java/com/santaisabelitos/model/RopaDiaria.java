package com.santaisabelitos.model;

public class RopaDiaria extends PedidoPrenda{
    double pesoKg;
    String tipoDetergente;

    public RopaDiaria(String fechaIngreso, String estado, String observaciones, String nombreCliente, double pesoKg, String tipoDetergente) {
        super(fechaIngreso, estado, observaciones, nombreCliente);
        this.pesoKg = pesoKg;
        this.tipoDetergente = tipoDetergente;
    }

    public RopaDiaria(String id, String fechaIngreso, String estado, String observaciones, String nombreCliente, double pesoKg, String tipoDetergente) {
        super(id, fechaIngreso, estado, observaciones, nombreCliente);
        this.pesoKg = pesoKg;
        this.tipoDetergente = tipoDetergente;
    }

    @Override
    public String getTipo() {
        return "ROPA DIARIA";
    }

    @Override
    public double calcularCostoTotal() {
        return (pesoKg * 2500) + ("Hipoalergénico".equalsIgnoreCase(tipoDetergente) ? 1500 : 0);
    }

    @Override
    public String getDetalle() {
        return pesoKg + "Kg | Tipo Detergente: " + tipoDetergente;
    }
    
    public double getPesoKg() {
        return pesoKg;
    }

    public void setPesoKg(double pesoKg) {
        this.pesoKg = pesoKg;
    }

    public String getTipoDetergente() {
        return tipoDetergente;
    }

    public void setTipoDetergente(String tipoDetergente) {
        this.tipoDetergente = tipoDetergente;
    }
}
