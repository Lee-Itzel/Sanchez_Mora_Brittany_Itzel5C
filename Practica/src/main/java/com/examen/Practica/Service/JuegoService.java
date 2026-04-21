package com.examen.Practica.Service;

import com.examen.Practica.Entity.*;
import com.examen.Practica.Repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

@Service
public class JuegoService {
    @Autowired
    private JugadorRepository jugadorRepo;

    @Autowired
    private PartidaRepository partidaRepo;

    @Autowired
    private TiroRepository tiroRepo;

    private Random random = new Random();

    public java.com.examen.Practica.Entity.Partida iniciarPrtida(Long jugadorId, double apuesta) {
        java.com.examen.Practica.Entity.Jugador jugador = jugadorRepo.findById(jugadorId)
                .orElseThrow(() -> new RuntimeException("Jugador no existe"));


    }
}
