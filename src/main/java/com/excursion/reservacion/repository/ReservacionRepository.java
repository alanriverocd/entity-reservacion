package com.excursion.reservacion.repository;

import com.excursion.reservacion.model.Reservacion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.Date;
import java.util.List;

@Repository
public class ReservacionRepository {

    @Autowired
    private JdbcTemplate jdbc;

    public List<Reservacion> findAll() {
        return jdbc.query("SELECT * FROM TBL_RESERVACION", (rs, rowNum) -> {
            Reservacion r = new Reservacion();
            r.setIdReserva(rs.getLong("ID_RESERVA"));
            r.setIdUsuario(rs.getLong("ID_USUARIO"));
            r.setIdExcursion(rs.getLong("ID_EXCURSION"));
            r.setFecha(rs.getDate("FECHA").toLocalDate());
            r.setEstado(rs.getString("ESTADO"));
            return r;
        });
    }

    public Reservacion findById(Long id) {
        return jdbc.queryForObject(
            "SELECT * FROM TBL_RESERVACION WHERE ID_RESERVA = ?",
            new Object[]{id},
            (rs, rowNum) -> {
                Reservacion r = new Reservacion();
                r.setIdReserva(rs.getLong("ID_RESERVA"));
                r.setIdUsuario(rs.getLong("ID_USUARIO"));
                r.setIdExcursion(rs.getLong("ID_EXCURSION"));
                r.setFecha(rs.getDate("FECHA").toLocalDate());
                r.setEstado(rs.getString("ESTADO"));
                return r;
            });
    }

    public void save(Reservacion r) {
        jdbc.update("INSERT INTO TBL_RESERVACION (ID_USUARIO, ID_EXCURSION, FECHA, ESTADO) VALUES (?, ?, ?, ?)",
            r.getIdUsuario(), r.getIdExcursion(), Date.valueOf(r.getFecha()), r.getEstado());
    }

    public void update(Reservacion r) {
        jdbc.update("UPDATE TBL_RESERVACION SET ID_USUARIO = ?, ID_EXCURSION = ?, FECHA = ?, ESTADO = ? WHERE ID_RESERVA = ?",
            r.getIdUsuario(), r.getIdExcursion(), Date.valueOf(r.getFecha()), r.getEstado(), r.getIdReserva());
    }

    public void delete(Long id) {
        jdbc.update("DELETE FROM TBL_RESERVACION WHERE ID_RESERVA = ?", id);
    }
}