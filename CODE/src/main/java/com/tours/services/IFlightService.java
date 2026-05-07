package com.tours.services;

import com.tours.models.Flight;
import com.tours.repos.FlightRepository;

import java.util.List;

public interface IFlightService {
    List<Flight> getAll();
    Flight getById(Long id);
    Flight saveFlight(Flight flight);
    void deleteById(Long id);
    Flight findByfName(String fName);


}
