package com.example.mispring.service;

import com.example.mispring.exception.NotFoundException;
import com.example.mispring.model.Etiqueta;
import com.example.mispring.repository.EtiquetaRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EtiquetaService {
    private final EtiquetaRepository etiquetaRepository;

    public EtiquetaService(EtiquetaRepository etiquetaRepository) {
        this.etiquetaRepository = etiquetaRepository;
    }

    public List<Etiqueta> obtenerTodas() {
        return etiquetaRepository.findAll();
    }

    public Etiqueta crear(Etiqueta etiqueta) {
        etiqueta.setTareas(new ArrayList<>());
        return etiquetaRepository.save(etiqueta);
    }

    public Etiqueta obtenerEtiqueta(Long id) {
        return etiquetaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Etiqueta no encontrada"));
    }

    public Etiqueta actualizar(Long id, Etiqueta etiqueta) {
        Etiqueta t = this.obtenerEtiqueta(id);
        t.setNombre(etiqueta.getNombre());
        return etiquetaRepository.save(t);
    }

    public void eliminar(Long id) {
        Etiqueta t = this.obtenerEtiqueta(id);
        etiquetaRepository.delete(t);
    }
}
