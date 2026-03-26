package com.example.bibliotecaduocv1.service;

import com.example.bibliotecaduocv1.model.Prestamo;
import com.example.bibliotecaduocv1.repository.PrestamoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PrestamoService {
    @Autowired
    private PrestamoRepository prestamoRepository;

    public List<Prestamo> listar() { return prestamoRepository.obtenerTodos(); }
    public Prestamo buscar(int id) { return prestamoRepository.buscarPorId(id); }
    public Prestamo crear(Prestamo p) { return prestamoRepository.guardar(p); }
    public Prestamo editar(Prestamo p) { return prestamoRepository.actualizar(p); }
    public boolean borrar(int id) { return prestamoRepository.eliminar(id); }
}
