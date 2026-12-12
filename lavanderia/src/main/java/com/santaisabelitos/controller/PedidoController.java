package com.santaisabelitos.controller;

import java.util.ArrayList;

import com.santaisabelitos.dao.PedidoDAO;
import com.santaisabelitos.model.PedidoPrenda;
import com.santaisabelitos.model.RopaCama;
import com.santaisabelitos.model.RopaDiaria;
import com.santaisabelitos.model.TrajeFormal;

public class PedidoController {
    private PedidoDAO PedidoDAO;

    public PedidoController(){
        this.PedidoDAO = new PedidoDAO();
    }

    //tipo, fechaIngreso, estado, observaciones, nombreCliente, tamano, esPlumonAlcolchado, pesoKg, tipoDetergente, cantidadPiezas, tipoTela
    public boolean registrarPedido (String tipo, String fechaIngreso, String estado, String observaciones, String nombreCliente, String tamano, Boolean esPlumonAlcolchado, double pesoKg, String tipoDetergente, int cantidadPiezas, String tipoTela){
        if (tipo == null || tipo.isBlank() || fechaIngreso == null || fechaIngreso.isBlank() || estado == null || estado.isBlank() || observaciones == null || observaciones.isBlank() || nombreCliente == null || nombreCliente.isBlank()) {
            return false;
        }
        try {
            if ("ROPA CAMA".equalsIgnoreCase(tipo)) {
                RopaCama ropaCama = new RopaCama(fechaIngreso,estado,observaciones,nombreCliente,tamano,esPlumonAlcolchado);
                return PedidoDAO.guardar(ropaCama);
            } else if ("ROPA DIARIA".equalsIgnoreCase(tipo)) {
                RopaDiaria ropaDiaria = new RopaDiaria(fechaIngreso, estado, observaciones, nombreCliente, pesoKg, tipoDetergente);
                return PedidoDAO.guardar(ropaDiaria);
            } else if ("TRAJE FORMAL".equalsIgnoreCase(tipo)) {
                TrajeFormal trajeFormal = new TrajeFormal(fechaIngreso, estado, observaciones, nombreCliente, cantidadPiezas, tipoTela);
                return PedidoDAO.guardar(trajeFormal);
            }
            return false;
        } catch (Exception e) {
            System.out.println("Datos invalidos: " + e.getMessage());
            return false;
        }
    }    

    public boolean actualizarPlan(int id, String tipo, String fechaIngreso, String estado, String observaciones, String nombreCliente, String tamano, Boolean esPlumonAlcolchado, double pesoKg, String tipoDetergente, int cantidadPiezas, String tipoTela){
        if (tipo == null || tipo.isBlank() || fechaIngreso == null || fechaIngreso.isBlank() || estado == null || estado.isBlank() || observaciones == null || observaciones.isBlank() || nombreCliente == null || nombreCliente.isBlank()) {
            return false;
        }
        try {
            if ("ROPA CAMA".equalsIgnoreCase(tipo)) {
                RopaCama ropaCama = new RopaCama(fechaIngreso,estado,observaciones,nombreCliente,tamano,esPlumonAlcolchado);
                return PedidoDAO.actualizar(ropaCama);
            } else if ("ROPA DIARIA".equalsIgnoreCase(tipo)) {
                RopaDiaria ropaDiaria = new RopaDiaria(fechaIngreso, estado, observaciones, nombreCliente, pesoKg, tipoDetergente);
                return PedidoDAO.actualizar(ropaDiaria);
            } else if ("TRAJE FORMAL".equalsIgnoreCase(tipo)) {
                TrajeFormal trajeFormal = new TrajeFormal(fechaIngreso, estado, observaciones, nombreCliente, cantidadPiezas, tipoTela);
                return PedidoDAO.actualizar(trajeFormal);
            }
            return false;
        } catch (Exception e) {
            System.out.println("Datos invalidos: " + e.getMessage());
            return false;
        }
    }

    public ArrayList<PedidoPrenda> obtenerPedido(){
        return PedidoDAO.obtenerTodas();
    }

    public boolean eliminarPedido (int id){
        if (id <= 0) {
            return false;
        }
        return PedidoDAO.eliminar(id);
    }
}