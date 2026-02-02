package com.projectoperations.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projectoperations.model.Location;
import com.projectoperations.model.LocationType;
import com.projectoperations.service.LocationService;

@RestController
@RequestMapping("/travel")
public class LocationController {
	private final LocationService service;
	
	public LocationController(LocationService service) {
		this.service = service;
		
	}
	

	@GetMapping("/locations")
	public ResponseEntity<List<Location>> getLocations(@RequestHeader(value = "Accept-Language", required = false) String language){
		return ResponseEntity.ok(service.getAllLocations());
		
	}


	@GetMapping("/locations/{type}/{code}")
	public ResponseEntity<Location> getLocation(
	@PathVariable String type,
	@PathVariable String code){
		try {
			LocationType loactionType = LocationType.valueOf(type);
			return service.getLocation(loactionType, code)
					.map(ResponseEntity :: ok)
					.orElse(ResponseEntity.notFound().build());
			
		} catch(IllegalArgumentException e) {
			return ResponseEntity.notFound().build();
			
		}
	}
	

	@PostMapping("/locations")
	public ResponseEntity<Location> createLocation(@RequestBody Location location){
		return ResponseEntity.status(HttpStatus.CREATED).body(service.createLocation(location));
		
}

	
	@PutMapping("/locations/{type}/{code}")
	public ResponseEntity<Location> updateLoaction(@PathVariable String type, @PathVariable String code,
			@RequestBody Location location){
		try {
			LocationType loactionType = LocationType.valueOf(type);
		    return service.updateLocation(loactionType, code, location)
		    		.map(ResponseEntity::ok)
		    		.orElse(ResponseEntity.notFound().build());
		} catch(IllegalArgumentException e) {
			return ResponseEntity.notFound().build();		
			
		}
		
	}
	
	
	@DeleteMapping("/locations/{type}/{code}")
	public ResponseEntity<Void> deleteLocation(@PathVariable String type, @PathVariable String code){
		try {
			LocationType locationType = LocationType.valueOf(type);
			boolean deleted = service.deleteLocation(locationType, code);
			return deleted? ResponseEntity.noContent().build()
					: ResponseEntity.notFound().build();
			
		} catch(IllegalArgumentException e) {
			return ResponseEntity.notFound().build();
		}
	}
	
}
