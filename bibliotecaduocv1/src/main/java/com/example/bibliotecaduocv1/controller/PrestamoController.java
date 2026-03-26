package com.example.bibliotecaduocv1.controller;

import com.example.bibliotecaduocv1.model.Prestamo;
import com.example.bibliotecaduocv1.service.PrestamoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/prestamos")
public class PrestamoController {

    @Autowired
    private PrestamoService prestamoService;

    @GetMapping
    public List<Prestamo> listar() {
        return prestamoService.listar();
    }

    @PostMapping
    public ResponseEntity<Prestamo> guardar(@RequestBody Prestamo p) {
        Prestamo nuevo = prestamoService.crear(p);
        return new ResponseEntity<>(nuevo, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public Prestamo obtenerPrestamo(@PathVariable int id) {
        return prestamoService.buscar(id);
    }

    @PutMapping("/{id}")
    public Prestamo actualizarPrestamo(@PathVariable int id, @RequestBody Prestamo p) {
        p.setId_prestamo(id);
        return prestamoService.editar(p);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminarPrestamo(@PathVariable int id) {
        prestamoService.borrar(id);
    }
}
