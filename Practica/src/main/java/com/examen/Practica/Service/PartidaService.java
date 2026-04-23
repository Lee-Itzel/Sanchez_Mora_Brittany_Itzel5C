package com.examen.Practica.Service;

import com.examen.Practica.Controller.DTO.IniciarPartidaDTO;
import com.examen.Practica.model.jugador.Jugador;
import com.examen.Practica.model.jugador.JugadorRepository;
import com.examen.Practica.model.partida.EstadoPartida;
import com.examen.Practica.model.partida.Partida;
import com.examen.Practica.model.partida.PartidaRepository;
import com.examen.Practica.model.tiro.Tiro;
import com.examen.Practica.model.tiro.TiroRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Random;

@Service
public class PartidaService {

    private final JugadorRepository jugadorRepository;
    private final PartidaRepository partidaRepository;
    private final TiroRepository tiroRepository;
    private final Random random = new Random();

    public PartidaService(JugadorRepository jugadorRepository, PartidaRepository partidaRepository, TiroRepository tiroRepository) {
        this.jugadorRepository = jugadorRepository;
        this.partidaRepository = partidaRepository;
        this.tiroRepository = tiroRepository;
    }

    public Partida iniciarPartida(IniciarPartidaDTO dto) {
        Jugador jugador = jugadorRepository.findById(dto.getJugadorId()).orElseThrow(() -> new IllegalArgumentException("Jugador no encontrado :/"));

        if (!jugador.isActivo())
            throw new IllegalArgumentException("El jugador no está activo :/");

        if (jugador.getSaldo() < dto.getApuesta())
            throw new IllegalArgumentException("Saldo insuficiente :c");

        jugador.setSaldo(jugador.getSaldo() - dto.getApuesta());
        jugadorRepository.save(jugador);

        Partida partida = new Partida();
        partida.setFecha(LocalDate.now());
        partida.setEstado(EstadoPartida.EN_JUEGO);
        partida.setApuesta(dto.getApuesta());
        partida.setJugador(jugador);

        return partidaRepository.save(partida);
    }

    public Tiro realizarTiro(Long partidaId) {
        Partida partida = partidaRepository.findById(partidaId).orElseThrow(() -> new IllegalArgumentException("Partida no encontrada :/"));

        int dado1 = random.nextInt(6) + 1;
        int dado2 = random.nextInt(6) + 1;
        int suma = dado1 + dado2;

        Tiro tiro = new Tiro();
        tiro.setPartida(partida);
        tiro.setValorDado1(dado1);
        tiro.setValorDado2(dado2);
        tiro.setSuma(suma);

        if (suma == 7 || suma == 11) {
            tiro.setEsGanador(true);
            partida.setEstado(EstadoPartida.FINALIZADA);
            Jugador jugador = partida.getJugador();
            jugador.setSaldo(jugador.getSaldo() + partida.getApuesta() * 2);
            jugadorRepository.save(jugador);
            partidaRepository.save(partida);
        } else if (suma == 2 || suma == 3 || suma == 12) {
            tiro.setEsGanador(false);
            partida.setEstado(EstadoPartida.FINALIZADA);
            partidaRepository.save(partida);
        }

        return tiroRepository.save(tiro);
    }

    public Partida finalizarPartidaManual(Long partidaId) {
        Partida partida = partidaRepository.findById(partidaId).orElseThrow(() -> new IllegalArgumentException("Partida no encontrada :D, preparate"));
        partida.setEstado(EstadoPartida.FINALIZADA);
        return partidaRepository.save(partida);
    }
