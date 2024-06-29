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
    public List<RentDTO> getAllRents() {
        List<Rent> rents = rentRepository.findAll();
        return rents.stream().map(this::convertToDto).toList();
    }

    public List<RentDTO> getByCustomer(String idCustomer) {
        List<Rent> rents = rentRepository.findByCustomer(idCustomer);
        return rents.stream().map(this::convertToDto).toList();
    }

    public RentDTO createRent(CreateRentDTO createRentDto) {
        Rent rent = convertToEntity(createRentDto);
        rentRepository.save(rent);
        return convertToDto(rent);
    }

    public RentDTO updateRent(Long id, UpdateRentDTO updateRentDto) {
        Optional<Rent> existingRent = rentRepository.findById(id);

        if(existingRent.isEmpty()) {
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
        rentDTO.setIdCustomer(rent.getId_Customer());
        rentDTO.setState(rent.getState());
        rentDTO.setIdReturnStation(rent.getId_ReturnStation());
        rentDTO.setIdRentStation(rent.getId_RentStation());
        rentDTO.setRentDateTime(rent.getRentDateTime());
        rentDTO.setRentDateTime(rent.getRentDateTime());
        rentDTO.setAmount(rent.getAmount());
        rentDTO.setIdFare(rent.getIdFare());
        return rentDTO;

    }

    private Rent convertToEntity(CreateRentDTO createRentDto){
        Rent rent = new Rent();
        rent.setId_Customer(createRentDto.getIdCustomer());
        rent.setState(createRentDto.getState());
        rent.setId_ReturnStation(createRentDto.getIdRentStation());
        rent.setRentDateTime(createRentDto.getRentDateTime());
        return rent;

    }

    private Rent convertToEntity(UpdateRentDTO updateRentDto){
        Rent rent = new Rent();
        rent.setState(updateRentDto.getState());
        rent.setId_RentStation(updateRentDto.getAmount());
        rent.setRentDateTime(updateRentDto.getReturnDateTime());
        rent.setAmount(updateRentDto.getAmount());
        return rent;

    }

}
