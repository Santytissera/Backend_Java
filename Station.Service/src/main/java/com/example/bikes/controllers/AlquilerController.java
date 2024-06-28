package com.example.bikes.controllers;

import com.example.bikes.dtos.AlquilerDTO;
import com.example.bikes.dtos.StationDto;
import com.example.bikes.dtos.input.CreateAlquilerDTO;
import com.example.bikes.dtos.input.UpdateAlquilerDTO;
import com.example.bikes.dtos.input.UpdateStationDto;
import com.example.bikes.services.AlquilerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/alquileres")
public class AlquilerController {

    @Autowired
    private AlquilerService  alquilerService;

    @GetMapping()
    public ResponseEntity<List<AlquilerDTO>> getAlquileres(){
        return ResponseEntity.ok(alquilerService.getAllAlquileres());
    }

    @GetMapping("/{id_cliente}")
    public ResponseEntity<List<AlquilerDTO>>getByCliente(@PathVariable ("id_cliente") String id_cliente){
        List<AlquilerDTO> alquileres = alquilerService.getByCliente(id_cliente);
        if (alquileres != null){
            return ResponseEntity.ok(alquileres);
        }else{
            return ResponseEntity.notFound().build();
        }

    }

    @PostMapping
    public ResponseEntity<AlquilerDTO> createAlquiler(@RequestBody CreateAlquilerDTO createAlquilerDTO){
        return ResponseEntity.ok(alquilerService.createAlquiler(createAlquilerDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AlquilerDTO> updateAlquiler(@PathVariable("id") Long id,
                                                      @RequestBody UpdateAlquilerDTO updateAlquilerDto) {
        AlquilerDTO updatedAlquilerDto = alquilerService.updateAlquiler(id,updateAlquilerDto);

        if (updatedAlquilerDto != null) {
            return ResponseEntity.ok(updatedAlquilerDto);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

}
