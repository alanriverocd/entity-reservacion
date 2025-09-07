package com.excursion.reservacion.model;

import java.time.LocalDate;

public class Reservacion {
    private Long idReserva;
    private Long idUsuario;
    private Long idExcursion;
    private LocalDate fecha;
    private String estado;

    public Long getIdReserva() { return idReserva; }
    public void setIdReserva(Long idReserva) { this.idReserva = idReserva; }

    public Long getIdUsuario() { return idUsuario; }
    public void setIdUsuario(Long idUsuario) { this.idUsuario = idUsuario; }

    public Long getIdExcursion() { return idExcursion; }
    public void setIdExcursion(Long idExcursion) { this.idExcursion = idExcursion; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}