package com.example.mispring.controller;

import com.example.mispring.model.Etiqueta;
import com.example.mispring.service.EtiquetaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/tags")
public class EtiquetaController {
    private final EtiquetaService etiquetaService;

    public EtiquetaController(EtiquetaService etiquetaService) {
        this.etiquetaService = etiquetaService;
    }

    @GetMapping
    public List<Etiqueta> getListaEtiquetas() {
        return etiquetaService.obtenerTodas();
    }

    @PostMapping
    public ResponseEntity<Etiqueta> crearEtiqueta(@RequestBody Etiqueta etiqueta) {
        return new ResponseEntity<>(etiquetaService.crear(etiqueta), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public Etiqueta obtenerEtiqueta(@PathVariable Long id) {
        return etiquetaService.obtenerEtiqueta(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> actualizar(@PathVariable Long id, @RequestBody Etiqueta etiqueta) {
        etiquetaService.actualizar(id, etiqueta);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        etiquetaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
