package com.tours.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.tours.models.Flight;

@Repository
public interface FlightRepository extends JpaRepository<Flight, Long> {
	Flight findByfName(String fName);
	}



