package com.example.bikes.controllers;

import com.example.bikes.dtos.RentDTO;
import com.example.bikes.dtos.input.CreateRentDTO;
import com.example.bikes.dtos.input.UpdateRentDTO;
import com.example.bikes.services.RentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/alquileres")
public class RentController {

    @Autowired
    private RentService rentService;

    @GetMapping()
    public ResponseEntity<List<RentDTO>> getAlquileres(){
        return ResponseEntity.ok(rentService.getAllAlquileres());
    }

    @GetMapping("/{id_cliente}")
    public ResponseEntity<List<RentDTO>>getByCliente(@PathVariable ("id_cliente") String id_cliente){
        List<RentDTO> alquileres = rentService.getByCliente(id_cliente);
        if (alquileres != null){
            return ResponseEntity.ok(alquileres);
        }else{
            return ResponseEntity.notFound().build();
        }

    }

    @PostMapping
    public ResponseEntity<RentDTO> createAlquiler(@RequestBody CreateRentDTO createRentDTO){
        return ResponseEntity.ok(rentService.createAlquiler(createRentDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<RentDTO> updateAlquiler(@PathVariable("id") Long id,
                                                  @RequestBody UpdateRentDTO updateRentDto) {
        RentDTO updatedRentDto = rentService.updateAlquiler(id, updateRentDto);

        if (updatedRentDto != null) {
            return ResponseEntity.ok(updatedRentDto);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

}
