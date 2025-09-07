package com.excursion.reservacion.controller;

import com.excursion.reservacion.model.Reservacion;
import com.excursion.reservacion.service.ReservacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reservaciones")
public class ReservacionController {

    @Autowired
    private ReservacionService service;

    @GetMapping
    public List<Reservacion> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Reservacion obtener(@PathVariable Long id) {
        return service.obtener(id);
    }

    @PostMapping
    public void guardar(@RequestBody Reservacion r) {
        service.guardar(r);
    }

    @PutMapping("/{id}")
    public void actualizar(@PathVariable Long id, @RequestBody Reservacion r) {
        r.setIdReserva(id);
        service.actualizar(r);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}