package com.projectoperations.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.projectoperations.model.Location;
import com.projectoperations.model.LocationType;
import com.projectoperations.repository.LocationRepository;

@Service
public class LocationService {
	private final LocationRepository repository;
	
	public LocationService(LocationRepository repository) {
		this.repository = repository;
		
	}
	//CREATE 
	public Location createLocation(Location location) {
		return repository.save(location);
		
	}
	//READ ALL
	public List<Location> getAllLocations(){
		return repository.findAll();
	}
	//READ ONE
	public Optional<Location> getLocation(LocationType type, String code){
		return repository.findByTypeAndCode(type, code);
		
	}
	//UPDATE
	public Optional<Location> updateLocation(LocationType type, String code, Location updated){
		return repository.findByTypeAndCode(type, code).map(existing ->{
			updated.setCode(code);
			updated.setType(type);
			return repository.save(updated);
});
	}
	
	//DELETE 
	public boolean deleteLocation(LocationType type, String code) {
		return repository.delete(type, code);
	}

}
