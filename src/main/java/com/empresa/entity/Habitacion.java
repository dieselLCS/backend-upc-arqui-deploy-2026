package com.empresa.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "habitacion")
public class Habitacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idHabitacion")
    private Integer idHabitacion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idTipoHabitacion", nullable = false)
    private DataCatalogo tipoHabitacion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idEstadoHabitacion", nullable = false)
    private DataCatalogo estadoHabitacion;

    @Column(name = "numero", nullable = false, unique = true, length = 10)
    private String numero;

    @Column(name = "piso")
    private Integer piso;

    @Column(name = "precioNoche", nullable = false, precision = 10, scale = 2)
    private BigDecimal precioNoche;
}
