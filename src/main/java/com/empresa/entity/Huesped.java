package com.empresa.entity;

import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "huesped")
public class Huesped {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idHuesped")
    private Integer idHuesped;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idUsuario", nullable = false)
    private Usuario usuario;

    @Column(name = "nacionalidad", length = 50)
    private String nacionalidad;

    @Column(name = "telefono", length = 20)
    private String telefono;

    @Column(name = "estado", length = 45)
    private String estado;
}
