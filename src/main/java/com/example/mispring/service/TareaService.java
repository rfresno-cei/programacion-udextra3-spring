package com.example.mispring.service;

import com.example.mispring.dto.ConteoCompletadas;
import com.example.mispring.dto.ConteoEtiquetas;
import com.example.mispring.exception.NotFoundException;
import com.example.mispring.model.Etiqueta;
import com.example.mispring.model.Tarea;
import com.example.mispring.repository.EtiquetaRepository;
import com.example.mispring.repository.TareaRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TareaService {
    private final TareaRepository tareaRepository;
    private final EtiquetaRepository etiquetaRepository;

    public TareaService(TareaRepository tareaRepository, EtiquetaRepository etiquetaRepository) {
        this.tareaRepository = tareaRepository;
        this.etiquetaRepository = etiquetaRepository;
    }

    public List<Tarea> obtenerTodas() {
        return tareaRepository.findAll();
    }

    public Tarea crear(Tarea tarea) {
        tarea.setEtiquetas(new ArrayList<>());
        return tareaRepository.save(tarea);
    }

    public Tarea obtenerTarea(Long id) {
        return tareaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Tarea no encontrada"));
    }

    public Tarea actualizar(Long id, Tarea tarea) {
        Tarea t = this.obtenerTarea(id);
        t.setNombre(tarea.getNombre());
        t.setCompletada(tarea.isCompletada());
        t.setDescripcion(tarea.getDescripcion());
        t.setFecha(tarea.getFecha());
        return tareaRepository.save(t);
    }

    public void eliminar(Long id) {
        Tarea t = this.obtenerTarea(id);
        tareaRepository.delete(t);
    }

    public Tarea asignarEtiqueta(Long etiquetaId, Long tareaId) {
        Tarea t = this.obtenerTarea(tareaId);
        Etiqueta e =  this.etiquetaRepository.findById(etiquetaId)
                .orElseThrow(() -> new NotFoundException("Etiqueta no encontrada"));
        t.getEtiquetas().add(e);
        e.getTareas().add(t);
        etiquetaRepository.save(e);
        return tareaRepository.save(t);
    }

    public Tarea quitarEtiqueta(Long etiquetaId, Long tareaId) {
        Tarea t = this.obtenerTarea(tareaId);
        Etiqueta e =  this.etiquetaRepository.findById(etiquetaId)
                .orElseThrow(() -> new NotFoundException("Etiqueta no encontrada"));
        t.getEtiquetas().remove(e);
        e.getTareas().remove(t);
        etiquetaRepository.save(e);
        return tareaRepository.save(t);
    }

    public List<ConteoCompletadas> obtenerCompletadas() {
        return tareaRepository.obtenerCompletadas();
    }

    public List<ConteoEtiquetas> obtenerEtiquetas() {
        return tareaRepository.obtenerEtiquetas();
    }
}
