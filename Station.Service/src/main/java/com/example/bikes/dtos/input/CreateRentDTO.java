package com.example.bikes.dtos.input;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateRentDTO {
    private String idCustomer;
    private int state;
    private Long idRentStation;
    private Date rentDateTime;
}
