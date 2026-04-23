package com.examen.Practica.model.partida;

import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PartidaRepository extends JpaRepository<Partida, Long> {

    List<Partida> findByJugadorId(Long jugadorId);

}