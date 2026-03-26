package com.example.bibliotecaduocv1.repository;

import com.example.bibliotecaduocv1.model.Prestamo;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;

@Repository
public class PrestamoRepository {
    private List<Prestamo> listaPrestamos = new ArrayList<>();
    private int ultimoId = 0;

    public List<Prestamo> obtenerTodos() {
        return listaPrestamos;
    }

    // ESTE ES EL QUE TE FALTABA O TENÍA OTRO NOMBRE
    public Prestamo buscarPorId(int id) {
        for (Prestamo p : listaPrestamos) {
            if (p.getId_prestamo() == id) {
                return p;
            }
        }
        return null;
    }

    public Prestamo guardar(Prestamo p) {
        ultimoId++;
        p.setId_prestamo(ultimoId);
        listaPrestamos.add(p);
        return p;
    }
    public Prestamo actualizar(Prestamo pActualizado) {
        for (int i = 0; i < listaPrestamos.size(); i++) {
            if (listaPrestamos.get(i).getId_prestamo().equals(pActualizado.getId_prestamo())) {
                listaPrestamos.set(i, pActualizado);
                return pActualizado;
            }
        }
        return null;
    }

    public boolean eliminar(int id) {
        return listaPrestamos.removeIf(p -> p.getId_prestamo() == id);
    }
}