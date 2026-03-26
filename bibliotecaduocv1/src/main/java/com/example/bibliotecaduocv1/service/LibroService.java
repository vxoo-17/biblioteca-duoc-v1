package com.example.bibliotecaduocv1.service;

import com.example.bibliotecaduocv1.model.Libro;
import com.example.bibliotecaduocv1.repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class LibroService {
    @Autowired
    private LibroRepository libroRepository;

    public List<Libro> getLibros(){
        return libroRepository.obtenerLibros();
    }

    public Libro saveLibro(Libro libro){
        return libroRepository.guardar(libro);
    }

    public Libro getLibroId(int id){
        return libroRepository.buscarPorId(id);
    }

    public Libro updateLibro(Libro libro){
        return libroRepository.actualizar(libro);
    }

    public String deleteLibro(int id){
        libroRepository.eliminar(id);
        return "producto eliminado";
    }

    public int totalLibrosV1(){
        return libroRepository.obtenerLibros().size();
    }

    public int totalLibrosV2(){
        return libroRepository.totalLibros();
    }

    public Libro getLibroIsbn(String isbn) {
        return libroRepository.buscarPorIsbn(isbn);
    }

    public List<Libro> getLibrosPorAnio(int anio) {
        return libroRepository.buscarPorAnio(anio);
    }

    public List<Libro> getLibrosPorAutor(String autor) {
        return libroRepository.buscarPorAutor(autor);
    }

    public Libro getMasAntiguo() {
        return libroRepository.obtenerMasAntiguo();
    }

    public Libro getMasNuevo() {
        return libroRepository.obtenerMasNuevo();
    }

    public List<Libro> getLibrosOrdenados() {
        return libroRepository.obtenerLibrosOrdenados();
    }
}
