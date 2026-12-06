package com.santaisabelitos.model;

public abstract class PedidoPrenda {
    private String id;
    private String fechaIngreso;
    private String estado;
    private String observaciones;
    private String nombreCliente;

    //CON ID
    public PedidoPrenda(String id,String fechaIngreso,String estado,String observaciones,String nombreCliente) {
        this.id = id;
        this.fechaIngreso = fechaIngreso;
        this.estado = estado;
        this.observaciones = observaciones;
        this.nombreCliente = nombreCliente;
    }

    //SIN ID
    public PedidoPrenda(String fechaIngreso,String estado,String observaciones,String nombreCliente) {
        this.fechaIngreso = fechaIngreso;
        this.estado = estado;
        this.observaciones = observaciones;
        this.nombreCliente = nombreCliente;
    }

    public abstract String getTipo();

    public abstract double calcularCostoTotal();

    public abstract String getDetalle();
        
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(String fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }
}
