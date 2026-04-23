package com.examen.Practica.Controller;

import com.examen.Practica.Controller.DTO.IniciarPartidaDTO;
import com.examen.Practica.Entity.Partida;
import com.examen.Practica.Service.PartidaService;
import com.examen.Practica.model.tiro.Tiro;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/partida")
@CrossOrigin({"*"})
public class PartidaController {

    private final PartidaService partidaService;

    public PartidaController(PartidaService partidaService) {
        this.partidaService = partidaService;
    }

    @PostMapping("/iniciar")
    public com.examen.Practica.Controller.Partida iniciarPartida(@RequestBody IniciarPartidaDTO dto) {
        return partidaService.iniciarPartida(dto);
    }

    @PostMapping("/tiro/{partidaId}")
    public Tiro realizarTiro(@PathVariable Long partidaId) {
        return partidaService.realizarTiro(partidaId);
    }

    @PutMapping("/finalizar/{partidaId}")
    public Partida finalizarPartidaManual(@PathVariable Long partidaId) {
        return partidaService.finalizarPartidaManual(partidaId);
    }