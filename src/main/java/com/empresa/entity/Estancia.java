package com.empresa.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "estancia")
public class Estancia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idEstancia")
    private Integer idEstancia;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idReserva", nullable = false)
    private Reserva reserva;

    @Column(name = "checkInReal")
    private LocalDateTime checkInReal;

    @Column(name = "checkOutReal")
    private LocalDateTime checkOutReal;

    @Column(name = "observaciones", columnDefinition = "TEXT")
    private String observaciones;
}
