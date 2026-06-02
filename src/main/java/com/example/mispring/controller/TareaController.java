package com.example.mispring.controller;

import com.example.mispring.dto.ConteoCompletadas;
import com.example.mispring.dto.ConteoEtiquetas;
import com.example.mispring.model.Tarea;
import com.example.mispring.service.TareaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TareaController {
    private final TareaService tareaService;

    public TareaController(TareaService tareaService) {
        this.tareaService = tareaService;
    }

    @GetMapping
    public List<Tarea> getListaTareas() {
        return tareaService.obtenerTodas();
    }

    @PostMapping
    public ResponseEntity<Tarea> crearTarea(@Valid @RequestBody Tarea tarea) {
        return new ResponseEntity<>(tareaService.crear(tarea), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public Tarea obtenerTarea(@PathVariable Long id) {
        return tareaService.obtenerTarea(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> actualizar(@PathVariable Long id, @Valid @RequestBody Tarea tarea) {
        tareaService.actualizar(id, tarea);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        tareaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{tareaId}/tags/{etiquetaId}")
    public Tarea asignarEtiqueta(@PathVariable Long tareaId, @PathVariable Long etiquetaId) {
        return tareaService.asignarEtiqueta(etiquetaId, tareaId);
    }

    @DeleteMapping("/{tareaId}/tags/{etiquetaId}")
    public Tarea eliminarEtiqueta(@PathVariable Long tareaId, @PathVariable Long etiquetaId) {
        return tareaService.quitarEtiqueta(etiquetaId, tareaId);
    }

    @GetMapping("/stats/completed")
    public List<ConteoCompletadas> obtenerCompletadas() {
        return tareaService.obtenerCompletadas();
    }

    @GetMapping("/stats/tags")
    public List<ConteoEtiquetas> obtenerEtiquetas() {
        return tareaService.obtenerEtiquetas();
    }
}
