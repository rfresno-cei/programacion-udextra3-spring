package com.example.mispring.repository;

import com.example.mispring.dto.ConteoCompletadas;
import com.example.mispring.dto.ConteoEtiquetas;
import com.example.mispring.model.Tarea;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TareaRepository extends JpaRepository<Tarea, Long> {
    List<Tarea> findByNombreContaining(String palabra);
    List<Tarea> findByCompletadaIsTrue();

    @Query("select t.completada as completada, count(t) as total from Tarea t group by t.completada")
    List<ConteoCompletadas> obtenerCompletadas();

    @Query("select t.id as id, t.nombre as nombre, size(t.etiquetas) as conteo from Tarea t group by t.id, t.nombre")
    List<ConteoEtiquetas> obtenerEtiquetas();
}
