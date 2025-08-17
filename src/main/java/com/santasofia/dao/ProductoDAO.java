package com.santasofia.dao;

import com.santasofia.config.DB;       // Clase de conexión a la base de datos
import com.santasofia.model.Producto; // Modelo que representa un producto
import java.sql.*;
import java.util.*;

/**
 * DAO (Data Access Object) para la entidad Producto.
 * Proporciona métodos para acceder a los datos de la tabla 'productos'.
 */
public class ProductoDAO {

    /**
     * Lista todos los productos registrados en la base de datos.
     *
     * @return Lista de objetos Producto ordenados por nombre
     * @throws Exception si ocurre un error de conexión o SQL
     */
    public List<Producto> listar() throws Exception {
        // Lista donde se guardarán los productos obtenidos
        List<Producto> out = new ArrayList<>();

        // try-with-resources asegura el cierre automático de la conexión y el PreparedStatement
        try (Connection c = DB.get();
             PreparedStatement ps = c.prepareStatement(
                 "SELECT id_producto, nombre, precio FROM productos ORDER BY nombre"
             )) {

            // Ejecuta la consulta y procesa los resultados
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    // Crea un nuevo objeto Producto con los datos obtenidos
                    out.add(new Producto(
                        rs.getInt(1),      // id_producto
                        rs.getString(2),   // nombre
                        rs.getBigDecimal(3) // precio
                    ));
                }
            }
        }

        // Retorna la lista de productos
        return out;
    }
}
