package com.example.bikes.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RentDTO {

    private Long id;

    private String id_Cliente;

    private int estado ;

    private Long id_Retiro;

    private Long id_devolucion;

    private Date fechaHoraRetiro;
    private Date fechaHoraDevolucion;

    private Long monto;

    private Long id_tarifa;
}
