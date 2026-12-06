package com.santaisabelitos.model;

public class RopaCama extends PedidoPrenda{
    private String tamano;
    private boolean esPlumonAlcolchado;

    public RopaCama(String fechaIngreso, String estado, String observaciones, String nombreCliente,String tamano,boolean esPlumonAlcolchado) {
        super(fechaIngreso, estado, observaciones, nombreCliente);
        this.tamano = tamano;
        this.esPlumonAlcolchado = esPlumonAlcolchado;
    }

    public RopaCama(String id, String fechaIngreso, String estado, String observaciones, String nombreCliente,String tamano,boolean esPlumonAlcolchado) {
        super(id, fechaIngreso, estado, observaciones, nombreCliente);
        this.tamano = tamano;
        this.esPlumonAlcolchado = esPlumonAlcolchado;
    }

    @Override
    public String getTipo() {
        return ("ROPA CAMA");
    }

    @Override
    public double calcularCostoTotal() {
        if ("1 plaza".equalsIgnoreCase(tamano)) {
            return 5000 + (esPlumonAlcolchado ? 3000 : 0);
        } else if ("2 plazas".equalsIgnoreCase(tamano)){
            return 7500 + (esPlumonAlcolchado ? 3000 : 0);
        } else if ("King".equalsIgnoreCase(tamano)) {
            return 9500 + (esPlumonAlcolchado ? 3000 : 0);
        } else {
            throw new IllegalArgumentException("Tamaño no válido: " + tamano);
        }
    }

    @Override
    public String getDetalle() {
        return tamano + " Plazas | Plumon Alcolchado: " + esPlumonAlcolchado;
    }

    public String getTamano() {
        return tamano;
    }

    public void setTamano(String tamano) {
        this.tamano = tamano;
    }

    public boolean isEsPlumonAlcolchado() {
        return esPlumonAlcolchado;
    }

    public void setEsPlumonAlcolchado(boolean esPlumonAlcolchado) {
        this.esPlumonAlcolchado = esPlumonAlcolchado;
    }
}
