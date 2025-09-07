package com.excursion.reservacion.service;

import com.excursion.reservacion.model.Reservacion;
import com.excursion.reservacion.repository.ReservacionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReservacionService {

    @Autowired
    private ReservacionRepository repo;

    public List<Reservacion> listar() {
        return repo.findAll();
    }

    public Reservacion obtener(Long id) {
        return repo.findById(id);
    }

    public void guardar(Reservacion r) {
        repo.save(r);
    }

    public void actualizar(Reservacion r) {
        repo.update(r);
    }

    public void eliminar(Long id) {
        repo.delete(id);
    }
}