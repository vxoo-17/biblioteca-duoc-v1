package com.example.bibliotecaduocv1.controller;

import com.example.bibliotecaduocv1.model.Libro;
import com.example.bibliotecaduocv1.service.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/libros")
public class LibroController {
    @Autowired
    private LibroService libroService;

    @GetMapping
    public List<Libro> listarLibros(){
        return libroService.getLibros();
    }

    @PostMapping
    public Libro agregarLibro(@RequestBody Libro libro){
        return libroService.saveLibro(libro);
    }

    @PutMapping("{id}")
    public Libro actualizarLibro(@PathVariable int id, @RequestBody Libro libro){
        return libroService.updateLibro(libro);
    }

    @DeleteMapping("{id}")
    public String actualizarLibro(@PathVariable int id){
        return libroService.deleteLibro(id);
    }

    @GetMapping("/total")
    public int totalLibrosv2(){
        return libroService.totalLibrosV2();
    }

    @GetMapping("/isbn/{isbn}")
    public Libro buscarPorIsbn(@PathVariable String isbn) {
        return libroService.getLibroIsbn(isbn);
    }

    @GetMapping("/anio/{anio}")
    public List<Libro> listarPorAnio(@PathVariable int anio) {
        return libroService.getLibrosPorAnio(anio);
    }

    @GetMapping("/autor/{autor}")
    public List<Libro> listarPorAutor(@PathVariable String autor) {
        return libroService.getLibrosPorAutor(autor);
    }

    @GetMapping("/antiguo")
    public Libro buscarMasAntiguo() {
        return libroService.getMasAntiguo();
    }

    @GetMapping("/nuevo")
    public Libro buscarMasNuevo() {
        return libroService.getMasNuevo();
    }

    @GetMapping("/ordenados")
    public List<Libro> listarOrdenados() {
        return libroService.getLibrosOrdenados();
    }
}
