package com.example.bikes.dtos.input;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateRentDTO {
    private int state;
    private Long idReturnStation;
    private LocalDateTime returnDateTime;
    private Long amount;
}
