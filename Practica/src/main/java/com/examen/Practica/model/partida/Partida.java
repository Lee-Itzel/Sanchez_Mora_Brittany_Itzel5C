package com.examen.Practica.model.partida;

import com.examen.Practica.model.jugador.Jugador;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "partida")
@Getter
@Setter
@NoArgsConstructor
public class Partida {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate fecha;

    @Enumerated(EnumType.STRING)
    private EstadoPartida estado;

    private double apuesta;

    @ManyToOne
    @JoinColumn(name = "id_jugador")
    private Jugador jugador;

}