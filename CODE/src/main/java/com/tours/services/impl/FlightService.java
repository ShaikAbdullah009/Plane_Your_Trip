package com.tours.services.impl;

import java.util.List;

import javax.transaction.Transactional;

import com.tours.services.IFlightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tours.models.Flight;
import com.tours.repos.FlightRepository;

@Service
public class FlightService implements IFlightService {

	@Autowired FlightRepository flightRepository;

	@Override
	public List<Flight> getAll() {
		return flightRepository.findAll();
	}

	@Override
	public Flight getById(Long id) {
		return   flightRepository.findById(id).get();
	}

	public Flight saveFlight(Flight flight) {
		return flightRepository.save(flight);
	}

	@Override
	public void deleteById(Long id) {
		flightRepository.deleteById(id);

	}

	@Override
	public Flight findByfName(String fName) {
		return flightRepository.findByfName(fName);
	}



}
