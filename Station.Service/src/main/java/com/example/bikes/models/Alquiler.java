package com.example.bikes.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;


@Entity
@Data
@Table(name = "ALQUILERES")
@NoArgsConstructor
@AllArgsConstructor
public class Alquiler {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;
    @Column(name = "ID_CLIENTE")
    private String id_Cliente;
    @Column(name = "ESTADO")
    private int estado ;
    @Column(name = "ESTACION_RETIRO")
    private Long id_Retiro;
    @Column(name = "ESTACION_DEVOLUCION")
    private Long id_devolucion;
    @Column(name = "FECHA_HORA_RETIRO")
    private Date fechaHoraRetiro;
    @Column(name = "FECHA_HORA_DEVOLUCION")
    private Date fechaHoraDevolucion;
    @Column(name = "MONTO")
    private Long monto;
    @Column(name = "ID_TARIFA")
    private Long id_tarifa;

}
