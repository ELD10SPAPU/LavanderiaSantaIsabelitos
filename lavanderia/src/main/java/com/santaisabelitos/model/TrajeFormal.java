package com.santaisabelitos.model;

public class TrajeFormal extends PedidoPrenda{
    private int cantidadPiezas;
    private String tipoTela;

    public TrajeFormal(String fechaIngreso, String estado, String observaciones, String nombreCliente,int cantidadPiezas, String tipoTela) {
        super(fechaIngreso, estado, observaciones, nombreCliente);
        this.cantidadPiezas = cantidadPiezas;
        this.tipoTela = tipoTela;
    }

    public TrajeFormal(String id, String fechaIngreso, String estado, String observaciones, String nombreCliente,int cantidadPiezas, String tipoTela) {
        super(id, fechaIngreso, estado, observaciones, nombreCliente);
        this.cantidadPiezas = cantidadPiezas;
        this.tipoTela = tipoTela;
    }

    @Override
    public String getTipo() {
        return "TRAJE FORMAL";
    }

    @Override
    public double calcularCostoTotal() {
        return (cantidadPiezas * 6500) + (("Seda".equalsIgnoreCase(tipoTela) || "Lana".equalsIgnoreCase(tipoTela) ? (2000 * cantidadPiezas) : 0));
    }

    @Override
    public String getDetalle() {
        return  cantidadPiezas + " Piezas | Tipo Tela: " + tipoTela;
    }

    public int getCantidadPiezas() {
        return cantidadPiezas;
    }

    public void setCantidadPiezas(int cantidadPiezas) {
        this.cantidadPiezas = cantidadPiezas;
    }

    public String getTipoTela() {
        return tipoTela;
    }

    public void setTipoTela(String tipoTela) {
        this.tipoTela = tipoTela;
    }
}
