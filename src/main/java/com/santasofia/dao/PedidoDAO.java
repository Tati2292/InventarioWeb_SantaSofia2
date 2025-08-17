package com.santasofia.dao;

import com.santasofia.config.DB;
import com.santasofia.model.Pedido;
import java.sql.*;
import java.util.*;

/**
 * DAO para la entidad Pedido.
 * Maneja creación de pedidos con detalle, listado por cliente y eliminación.
 */
public class PedidoDAO {

    /**
     * Crea un nuevo pedido con su detalle en una transacción.
     *
     * @param idCliente  ID del cliente que realiza el pedido
     * @param idProducto ID del producto incluido en el pedido
     * @param cantidad   Cantidad del producto
     * @return ID del pedido creado
     * @throws Exception si ocurre un error SQL o de conexión
     */
    public int crearConDetalle(int idCliente, int idProducto, int cantidad) throws Exception {
        // Sentencias SQL
        String insertPedido = "INSERT INTO pedidos(id_cliente, estado) VALUES(?, 'Pendiente')";
        String getPrecio = "SELECT precio FROM productos WHERE id_producto=?";
        String insertDetalle = "INSERT INTO detalle_pedidos(id_pedido, id_producto, cantidad, precio_unitario) VALUES(?,?,?,?)";

        // Conexión y manejo transaccional
        try (Connection c = DB.get()) {
            c.setAutoCommit(false); // Desactiva autocommit para controlar la transacción manualmente

            try (PreparedStatement psP = c.prepareStatement(insertPedido, Statement.RETURN_GENERATED_KEYS)) {
                // Inserta el pedido
                psP.setInt(1, idCliente);
                psP.executeUpdate();

                // Obtiene el ID generado del pedido
                int idPedido;
                try (ResultSet gk = psP.getGeneratedKeys()) {
                    gk.next();
                    idPedido = gk.getInt(1);
                }

                // Obtiene el precio unitario del producto
                double precio;
                try (PreparedStatement psG = c.prepareStatement(getPrecio)) {
                    psG.setInt(1, idProducto);
                    try (ResultSet rs = psG.executeQuery()) {
                        if (!rs.next()) throw new SQLException("Producto no encontrado");
                        precio = rs.getBigDecimal(1).doubleValue();
                    }
                }

                // Inserta el detalle del pedido
                try (PreparedStatement psD = c.prepareStatement(insertDetalle)) {
                    psD.setInt(1, idPedido);
                    psD.setInt(2, idProducto);
                    psD.setInt(3, cantidad);
                    psD.setDouble(4, precio);
                    psD.executeUpdate();
                }

                // Confirma la transacción
                c.commit();
                return idPedido;

            } catch (Exception e) {
                // Si algo falla, revierte todos los cambios
                c.rollback();
                throw e;
            } finally {
                // Restaura autocommit a su valor por defecto
                c.setAutoCommit(true);
            }
        }
    }

    /**
     * Lista los pedidos de un cliente específico con su total calculado.
     *
     * @param idCliente ID del cliente
     * @return Lista de pedidos
     * @throws Exception si ocurre un error SQL o de conexión
     */
    public List<Pedido> listarPorCliente(int idCliente) throws Exception {
        String sql = "SELECT p.id_pedido, p.fecha, p.estado, c.nombre, " +
                     "SUM(d.cantidad*d.precio_unitario) total " +
                     "FROM pedidos p " +
                     "JOIN clientes c ON c.id_cliente = p.id_cliente " +
                     "LEFT JOIN detalle_pedidos d ON d.id_pedido = p.id_pedido " +
                     "WHERE p.id_cliente = ? " +
                     "GROUP BY p.id_pedido, p.fecha, p.estado, c.nombre " +
                     "ORDER BY p.fecha DESC";

        List<Pedido> list = new ArrayList<>();

        try (Connection c = DB.get();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, idCliente);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Pedido p = new Pedido();
                    p.setIdPedido(rs.getInt("id_pedido"));
                    p.setFecha(rs.getTimestamp("fecha").toLocalDateTime());
                    p.setEstado(rs.getString("estado"));
                    p.setClienteNombre(rs.getString("nombre"));
                    p.setIdCliente(idCliente);
                    p.setTotal(rs.getDouble("total"));
                    list.add(p);
                }
            }
        }
        return list;
    }

    /**
     * Elimina un pedido y su detalle.
     * Se eliminan primero los registros hijos (detalle) y luego el pedido.
     *
     * @param idPedido ID del pedido a eliminar
     * @throws Exception si ocurre un error SQL o de conexión
     */
    public void eliminar(int idPedido) throws Exception {
        try (Connection c = DB.get()) {
            // Elimina detalle del pedido
            try (PreparedStatement ps = c.prepareStatement(
                    "DELETE FROM detalle_pedidos WHERE id_pedido=?")) {
                ps.setInt(1, idPedido);
                ps.executeUpdate();
            }
            // Elimina el pedido
            try (PreparedStatement ps2 = c.prepareStatement(
                    "DELETE FROM pedidos WHERE id_pedido=?")) {
                ps2.setInt(1, idPedido);
                ps2.executeUpdate();
            }
        }
    }
}
