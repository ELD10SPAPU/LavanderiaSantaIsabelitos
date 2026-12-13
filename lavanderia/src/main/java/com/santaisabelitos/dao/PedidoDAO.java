package com.santaisabelitos.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;

import com.santaisabelitos.database.ConexionDB;
import com.santaisabelitos.model.PedidoPrenda;
import com.santaisabelitos.model.RopaCama;
import com.santaisabelitos.model.RopaDiaria;
import com.santaisabelitos.model.TrajeFormal;

public class PedidoDAO {
    public ArrayList<PedidoPrenda> obtenerTodas(){
        ArrayList<PedidoPrenda> lista = new ArrayList<>();
        String sql_select = "SELECT id, tipo, fechaIngreso, estado, observaciones, nombreCliente, tamano, esPlumonAlcolchado, pesoKg, tipoDetergente, cantidadPiezas, tipoTela FROM pedidos_prenda ORDER BY tipo";
        try (Connection conn = ConexionDB.obtenerConexion()){
            PreparedStatement ps = conn.prepareStatement(sql_select);
            ResultSet rs = ps.executeQuery();
            while (rs.next()){
                int id = rs.getInt("id");
                String tipo = rs.getString("tipo");
                String fechaIngreso = rs.getString("fechaIngreso");
                String estado = rs.getString("estado");
                String observaciones = rs.getString("observaciones");
                String nombreCliente = rs.getString("nombreCliente");
                if ("ROPA CAMA".equalsIgnoreCase(tipo)){
                    String tamano = rs.getString("tamano");
                    boolean esPlumonAlcolchado = "S".equals(rs.getString("esPlumonAlcolchado"));
                    lista.add(new RopaCama(id, fechaIngreso, estado, observaciones, nombreCliente, tamano, esPlumonAlcolchado));
                } else if ("ROPA DIARIA".equalsIgnoreCase(tipo)){
                    double pesoKg = rs.getDouble("pesoKg");
                    String tipoDetergente = rs.getString("tipoDetergente");
                    lista.add(new RopaDiaria(id, fechaIngreso, estado, observaciones, nombreCliente, pesoKg, tipoDetergente));
                } else if ("TRAJE FORMAL".equalsIgnoreCase(tipo)){
                    int cantidadPiezas = rs.getInt("cantidadPiezas");
                    String tipoTela = rs.getString("tipoTela");
                    lista.add(new TrajeFormal(id, fechaIngreso, estado, observaciones, nombreCliente, cantidadPiezas, tipoTela));
                }
            }
        } catch (SQLException e){
            System.out.println("Error al listar: " + e.getMessage());
        }
        return lista;
    }

    public boolean guardar(PedidoPrenda pedidoPrenda){
        String sql_insert = "INSERT INTO pedidos_prenda (tipo, fechaIngreso, estado, observaciones, nombreCliente, tamano, esPlumonAlcolchado, pesoKg, tipoDetergente, cantidadPiezas, tipoTela) VALUES (?,TO_DATE(?,'YYYY-MM-DD'),?,?,?,?,?,?,?,?,?)";
        try (Connection conn = ConexionDB.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql_insert)){
                ps.setString(1, pedidoPrenda.getTipo());
                ps.setString(2, pedidoPrenda.getFechaIngreso());
                ps.setString(3, pedidoPrenda.getEstado());
                ps.setString(4, pedidoPrenda.getObservaciones());
                ps.setString(5, pedidoPrenda.getNombreCliente());
                if (pedidoPrenda instanceof RopaCama ropaCama){
                    ps.setString(6, ropaCama.getTamano());
                    ps.setString(7, ropaCama.isEsPlumonAlcolchado() ? "S" : "N");
                    ps.setNull(8, Types.NUMERIC);
                    ps.setNull(9, Types.VARCHAR);
                    ps.setNull(10,Types.INTEGER);
                    ps.setNull(11,Types.VARCHAR);
                } else if (pedidoPrenda instanceof RopaDiaria ropaDiaria){
                    ps.setNull(6, Types.CHAR);
                    ps.setNull(7, Types.CHAR);
                    ps.setDouble(8, ropaDiaria.getPesoKg());
                    ps.setString(9, ropaDiaria.getTipoDetergente());
                    ps.setNull(10,Types.INTEGER);
                    ps.setNull(11,Types.VARCHAR);
                } else if (pedidoPrenda instanceof TrajeFormal trajeFormal) {
                    ps.setNull(6, Types.CHAR);
                    ps.setNull(7, Types.CHAR);
                    ps.setNull(8, Types.NUMERIC);
                    ps.setNull(9, Types.VARCHAR);
                    ps.setInt(10, trajeFormal.getCantidadPiezas());
                    ps.setString(11, trajeFormal.getTipoTela());
                }
                int filasAfectadas = ps.executeUpdate();
                return filasAfectadas > 0;
            } catch (SQLException e){
                System.out.println("Error al guardar: " + e.getMessage());
                return false;
            }
    }

    public boolean actualizar(PedidoPrenda pedidoPrenda){
        String sql_update = "UPDATE pedidos_prenda SET tipo = ?, fechaIngreso = TO_DATE(?, 'YYYY-MM-DD'), estado = ?, observaciones = ?, nombreCliente = ?, tamano = ?, esPlumonAlcolchado = ?, pesoKg = ?, tipoDetergente = ?, cantidadPiezas = ?, tipoTela = ? WHERE id = ?";
        try (Connection conn = ConexionDB.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql_update)){
                ps.setString(1, pedidoPrenda.getTipo());
                ps.setString(2, pedidoPrenda.getFechaIngreso());
                ps.setString(3, pedidoPrenda.getEstado());
                ps.setString(4, pedidoPrenda.getObservaciones());
                ps.setString(5, pedidoPrenda.getNombreCliente());
                if (pedidoPrenda instanceof RopaCama ropaCama){
                    ps.setString(6, ropaCama.getTamano());
                    ps.setString(7, ropaCama.isEsPlumonAlcolchado() ? "S" : "N");
                    ps.setNull(8, Types.NUMERIC);
                    ps.setNull(9, Types.VARCHAR);
                    ps.setNull(10,Types.INTEGER);
                    ps.setNull(11,Types.VARCHAR);
                } else if (pedidoPrenda instanceof RopaDiaria ropaDiaria){
                    ps.setNull(6, Types.CHAR);
                    ps.setNull(7, Types.CHAR);
                    ps.setDouble(8, ropaDiaria.getPesoKg());
                    ps.setString(9, ropaDiaria.getTipoDetergente());
                    ps.setNull(10,Types.INTEGER);
                    ps.setNull(11,Types.VARCHAR);
                } else if (pedidoPrenda instanceof TrajeFormal trajeFormal) {
                    ps.setNull(6, Types.CHAR);
                    ps.setNull(7, Types.CHAR);
                    ps.setNull(8, Types.NUMERIC);
                    ps.setNull(9, Types.VARCHAR);
                    ps.setInt(10, trajeFormal.getCantidadPiezas());
                    ps.setString(11, trajeFormal.getTipoTela());
                }
                ps.setInt(12, pedidoPrenda.getId());
                int filasAfectadas = ps.executeUpdate();
                return filasAfectadas > 0;
            } catch (SQLException e){
                System.out.println("Error al actualizar: " + e.getMessage());
                return false;
            }
    }

    public boolean eliminar(int id){
        String sql_delete = "DELETE FROM pedidos_prenda WHERE id = ?";
                try (Connection conn = ConexionDB.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql_delete)){
                ps.setInt(1, id);

                int filasAfectadas = ps.executeUpdate();
                return filasAfectadas > 0;
            } catch (SQLException e){
                System.out.println("Error al eliminar: " + e.getMessage());
                return false;
            }
    }
}