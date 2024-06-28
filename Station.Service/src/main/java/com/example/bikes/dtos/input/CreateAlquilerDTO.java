package com.example.bikes.dtos.input;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateAlquilerDTO {
    private String id_Cliente;
    private int estado;
    private Long id_Retiro;
    private Date fechaHoraRetiro;
}
