package com.example.bikes.services;

import com.example.bikes.dtos.AlquilerDTO;
import com.example.bikes.dtos.input.CreateAlquilerDTO;
import com.example.bikes.dtos.input.UpdateAlquilerDTO;
import com.example.bikes.models.Alquiler;
import com.example.bikes.models.Station;
import com.example.bikes.repositories.AlquilerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class AlquilerService {
    @Autowired
    private AlquilerRepository  alquilerRepository;
    public List<AlquilerDTO> getAllAlquileres() {
        List<Alquiler> alquileres = alquilerRepository.findAll();
        return alquileres.stream().map(this::convertToDto).toList();
    }

    public List<AlquilerDTO> getByCliente(String id_cliente) {
        List<Alquiler> alquileres = alquilerRepository.findByCliente(id_cliente);
        return alquileres.stream().map(this::convertToDto).toList();
    }

    public AlquilerDTO createAlquiler(CreateAlquilerDTO createAlquilerDto) {
        Alquiler alquiler = convertToEntity(createAlquilerDto);
        alquilerRepository.save(alquiler);
        return convertToDto(alquiler);
    }

    public AlquilerDTO updateAlquiler(Long id, UpdateAlquilerDTO updateAlquilerDto) {
        Optional<Alquiler> existingAlquiler = alquilerRepository.findById(id);

        if(existingAlquiler.isEmpty()) {
            return null;
        }

        Alquiler alquiler = convertToEntity(updateAlquilerDto);
        alquiler.setId(id);
        Alquiler updatedAlquiler = alquilerRepository.save(alquiler);



        return convertToDto(updatedAlquiler);
    }

    private AlquilerDTO convertToDto(Alquiler alquiler){
        AlquilerDTO alquilerDTO = new AlquilerDTO();
        alquilerDTO.setId(alquiler.getId());
        alquilerDTO.setId_Cliente(alquiler.getId_Cliente());
        alquilerDTO.setEstado(alquiler.getEstado());
        alquilerDTO.setId_Retiro(alquiler.getId_Retiro());
        alquilerDTO.setId_devolucion(alquiler.getId_devolucion());
        alquilerDTO.setFechaHoraRetiro(alquiler.getFechaHoraRetiro());
        alquilerDTO.setFechaHoraDevolucion(alquiler.getFechaHoraDevolucion());
        alquilerDTO.setMonto(alquiler.getMonto());
        alquilerDTO.setId_tarifa(alquiler.getId_tarifa());
        return alquilerDTO;

    }

    private Alquiler convertToEntity(CreateAlquilerDTO createAlquilerDto){
        Alquiler alquiler = new Alquiler();
        alquiler.setId_Cliente(createAlquilerDto.getId_Cliente());
        alquiler.setEstado(createAlquilerDto.getEstado());
        alquiler.setId_Retiro(createAlquilerDto.getId_Retiro());
        alquiler.setFechaHoraRetiro(createAlquilerDto.getFechaHoraRetiro());
        return alquiler;

    }

    private Alquiler convertToEntity(UpdateAlquilerDTO updateAlquilerDto){
        Alquiler alquiler = new Alquiler();
        alquiler.setEstado(updateAlquilerDto.getEstado());
        alquiler.setId_devolucion(updateAlquilerDto.getId_devolucion());
        alquiler.setFechaHoraDevolucion(updateAlquilerDto.getFechaHoraDevolucion());
        alquiler.setMonto(updateAlquilerDto.getMonto());
        return alquiler;

    }

}
