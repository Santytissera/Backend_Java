package com.example.bikes.services;

import com.example.bikes.dtos.RentDTO;
import com.example.bikes.dtos.input.CreateRentDTO;
import com.example.bikes.dtos.input.UpdateRentDTO;
import com.example.bikes.models.Rent;
import com.example.bikes.repositories.RentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RentService {
    @Autowired
    private RentRepository rentRepository;
    public List<RentDTO> getAllAlquileres() {
        List<Rent> alquileres = rentRepository.findAll();
        return alquileres.stream().map(this::convertToDto).toList();
    }

    public List<RentDTO> getByCliente(String id_cliente) {
        List<Rent> alquileres = rentRepository.findByCliente(id_cliente);
        return alquileres.stream().map(this::convertToDto).toList();
    }

    public RentDTO createAlquiler(CreateRentDTO createRentDto) {
        Rent rent = convertToEntity(createRentDto);
        rentRepository.save(rent);
        return convertToDto(rent);
    }

    public RentDTO updateAlquiler(Long id, UpdateRentDTO updateRentDto) {
        Optional<Rent> existingAlquiler = rentRepository.findById(id);

        if(existingAlquiler.isEmpty()) {
            return null;
        }

        Rent rent = convertToEntity(updateRentDto);
        rent.setId(id);
        Rent updatedRent = rentRepository.save(rent);



        return convertToDto(updatedRent);
    }

    private RentDTO convertToDto(Rent rent){
        RentDTO rentDTO = new RentDTO();
        rentDTO.setId(rent.getId());
        rentDTO.setId_Cliente(rent.getId_Cliente());
        rentDTO.setEstado(rent.getEstado());
        rentDTO.setId_Retiro(rent.getId_Retiro());
        rentDTO.setId_devolucion(rent.getId_devolucion());
        rentDTO.setFechaHoraRetiro(rent.getFechaHoraRetiro());
        rentDTO.setFechaHoraDevolucion(rent.getFechaHoraDevolucion());
        rentDTO.setMonto(rent.getMonto());
        rentDTO.setId_tarifa(rent.getId_tarifa());
        return rentDTO;

    }

    private Rent convertToEntity(CreateRentDTO createRentDto){
        Rent rent = new Rent();
        rent.setId_Cliente(createRentDto.getId_Cliente());
        rent.setEstado(createRentDto.getEstado());
        rent.setId_Retiro(createRentDto.getId_Retiro());
        rent.setFechaHoraRetiro(createRentDto.getFechaHoraRetiro());
        return rent;

    }

    private Rent convertToEntity(UpdateRentDTO updateRentDto){
        Rent rent = new Rent();
        rent.setEstado(updateRentDto.getEstado());
        rent.setId_devolucion(updateRentDto.getId_devolucion());
        rent.setFechaHoraDevolucion(updateRentDto.getFechaHoraDevolucion());
        rent.setMonto(updateRentDto.getMonto());
        return rent;

    }

}
