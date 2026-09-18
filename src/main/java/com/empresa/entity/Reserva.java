package com.empresa.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "reserva")
public class Reserva {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idReserva")
    private Integer idReserva;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idHuesped", nullable = false)
    private Huesped huesped;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idHabitacion", nullable = false)
    private Habitacion habitacion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idEstadoReserva", nullable = false)
    private DataCatalogo estadoReserva;

    @Column(name = "fechaReserva")
    private LocalDateTime fechaReserva;

    @Column(name = "fechaEntrada", nullable = false)
    private LocalDate fechaEntrada;

    @Column(name = "fechaSalida", nullable = false)
    private LocalDate fechaSalida;
}
