package com.example.bikes.controllers;

import com.example.bikes.dtos.StationDto;
import com.example.bikes.dtos.input.CreateStationDto;
import com.example.bikes.dtos.input.UpdateStationDto;
import com.example.bikes.repositories.StationRepository;
import com.example.bikes.services.StationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/stations")
public class StationController {
    @Autowired
    private StationService _stationService;

    @GetMapping()
    public ResponseEntity<List<StationDto>> getStations() {
        return ResponseEntity.ok(_stationService.getAllStations());
    }

    @GetMapping("closestToPoint")
    public ResponseEntity<StationDto> getStations(@RequestParam(name = "logitude", required = true) double longitude,
                                                        @RequestParam(name = "latitude", required = true) double latitude) {
        return ResponseEntity.ok(_stationService.getClosestToPoint(longitude, latitude));
    }


    @PostMapping()
    public ResponseEntity<StationDto> createStation(CreateStationDto createStationDto) {
        return ResponseEntity.ok(_stationService.createStation(createStationDto));
    }

    @PutMapping()
    public ResponseEntity<StationDto> updateStation(UpdateStationDto updateStationDto) {
        StationDto updatedStationDto = _stationService.updateStation(updateStationDto);

        if (updatedStationDto != null) {
            return ResponseEntity.ok(updatedStationDto);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
