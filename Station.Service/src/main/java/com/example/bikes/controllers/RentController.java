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
@RequestMapping("api/v1/rents")
public class RentController {

    @Autowired
    private RentService rentService;

    @GetMapping()
    public ResponseEntity<List<RentDTO>> getRents(){
        return ResponseEntity.ok(rentService.getAllRents());
    }

    @GetMapping("/{idCustomer}")
    public ResponseEntity<List<RentDTO>>getByCustomer(@PathVariable ("idCustomer") String idCustomer){
        List<RentDTO> rents = rentService.getByCustomer(idCustomer);
        if (rents != null){
            return ResponseEntity.ok(rents);
        }else{
            return ResponseEntity.notFound().build();
        }

    }

    @PostMapping
    public ResponseEntity<RentDTO> createRent(@RequestBody CreateRentDTO createRentDTO){
        return ResponseEntity.ok(rentService.createRent(createRentDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<RentDTO> updateRent(@PathVariable("id") Long id,
                                                  @RequestBody UpdateRentDTO updateRentDto) {
        RentDTO updatedRentDto = rentService.updateRent(id, updateRentDto);

        if (updatedRentDto != null) {
            return ResponseEntity.ok(updatedRentDto);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

}
