package com.tours.services.impl;

import java.nio.file.Paths;
import java.util.List;

import javax.servlet.ServletContext;

import com.tours.models.Place;
import com.tours.services.IPlaceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.tours.repos.PlaceRepository;

@Service
public class PlaceService  implements IPlaceService {

	@Autowired PlaceRepository placeRepository;
	public List<Place> listAll(){
		return placeRepository.findAll();
	}

	public void deleteById(Long id) {
		placeRepository.deleteById(id);
	}

	@Override
	public Place getById(Long id) {
		return placeRepository.findById(id).get();
	}

	@Override
	public Place addPlaces(Place p) {
		return placeRepository.save(p);
	}

	@Override
	public Place updatePlaces(Place p) {
		return placeRepository.save(p);
	}

	@Override
	public Place getByPlaceName(String pname) {
		return placeRepository.findBypname(pname);
	}

}
