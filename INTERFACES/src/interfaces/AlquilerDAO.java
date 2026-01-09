/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package interfaces;

/**
 *
 * @author Juan
 */


import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class AlquilerDAO {

    public List<Alquiler> buscarPorRango(LocalDate inicio, LocalDate fin) throws Exception {
        if (inicio == null || fin == null) {
            throw new IllegalArgumentException("Las fechas no pueden ser nulas.");
        }
        if (fin.isBefore(inicio)) {
            throw new IllegalArgumentException("La fecha fin no puede ser anterior a la fecha inicio.");
        }

        String sql = """
            SELECT
              a.expediente, a.fecha_entrada, a.meses_estimados, a.estado_cobro,
              c.id AS c_id, c.nombre AS c_nombre,
              v.id AS v_id, v.referencia, v.ubicacion, v.precio_mensual
            FROM alquiler a
            JOIN cliente c ON a.cliente_id = c.id
            JOIN vivienda v ON a.vivienda_id = v.id
            WHERE a.fecha_entrada BETWEEN ? AND ?
            ORDER BY a.fecha_entrada DESC
        """;

        List<Alquiler> lista = new ArrayList<>();

        try (Connection con = BD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
  
            ps.setDate(1, Date.valueOf(inicio));
            ps.setDate(2, Date.valueOf(fin));

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Cliente cli = new Cliente();
                    cli.setId(rs.getInt("c_id"));
                    cli.setNombre(rs.getString("c_nombre"));

                    Vivienda viv = new Vivienda();
                    viv.setId(rs.getInt("v_id"));
                    viv.setReferencia(rs.getString("referencia"));
                    viv.setUbicacion(rs.getString("ubicacion"));
                    viv.setPrecioMensual(rs.getBigDecimal("precio_mensual"));

                    Alquiler alq = new Alquiler();
                    alq.setExpediente(rs.getString("expediente"));
                    alq.setFechaEntrada(rs.getDate("fecha_entrada").toLocalDate());
                    alq.setMesesEstimados(rs.getInt("meses_estimados"));
                    alq.setEstadoCobro(rs.getString("estado_cobro"));
                    alq.setCliente(cli);
                    alq.setVivienda(viv);

                    lista.add(alq);
                }
            }
        }

        return lista;
    }
}
