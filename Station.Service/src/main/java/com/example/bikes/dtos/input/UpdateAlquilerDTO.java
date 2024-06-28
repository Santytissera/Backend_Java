package com.example.bikes.dtos.input;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateAlquilerDTO {
    private int estado;
    private Long id_devolucion;
    private Date fechaHoraDevolucion;
    private Long monto;
}
