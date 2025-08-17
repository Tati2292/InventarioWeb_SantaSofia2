package com.santasofia.dao;

import com.santasofia.config.DB;       // Clase de conexión a la base de datos
import com.santasofia.model.Cliente;   // Modelo de datos Cliente

import java.sql.*; 
import java.util.*;

/**
 * DAO (Data Access Object) para la entidad Cliente.
 * Contiene métodos para interactuar con la tabla 'clientes'.
 */
public class ClienteDAO {

    /**
     * Obtiene la lista de clientes desde la base de datos.
     *
     * @return Lista de objetos Cliente ordenados por nombre
     * @throws Exception si hay problemas de conexión o SQL
     */
    public List<Cliente> listar() throws Exception {
        // Lista de salida para almacenar los clientes obtenidos
        List<Cliente> out = new ArrayList<>();

        // try-with-resources: asegura el cierre automático de la conexión, PreparedStatement y ResultSet
        try (Connection c = DB.get(); 
             PreparedStatement ps = c.prepareStatement(
                     "SELECT id_cliente, nombre FROM clientes ORDER BY nombre")) {

            // Ejecuta la consulta
            try (ResultSet rs = ps.executeQuery()) {

                // Recorre los resultados y crea objetos Cliente
                while (rs.next()) {
                    // Usa el constructor Cliente(int id, String nombre)
                    out.add(new Cliente(
                        rs.getInt(1),   // id_cliente
                        rs.getString(2) // nombre
                    ));
                }
            }
        }

        // Devuelve la lista de clientes
        return out;
    }
}
