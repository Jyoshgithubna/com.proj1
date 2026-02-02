package com.projectoperations.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.projectoperations.model.Location;
import com.projectoperations.model.LocationType;

import jakarta.annotation.PostConstruct;

@Repository
public class LocationRepository {
	
	private final Map<String, Location> data = new HashMap<>();
	
	private String key(LocationType type, String code) {
		return type + "|" + code;
	}
	
	//@PostConstruct 
	/*
	 * public void loadData() { data.put("country|IN", new Location("IN", "India",
	 * LocationType.country, 20.5937, 78.9629, "Country in Asia", null, null));
	 * 
	 * data.put("city|DEL", new Location("DEL", "Delhi", LocationType.city, 28.6139,
	 * 77.2090, "Capital city", "IN", LocationType.country));
	 * 
	 * data.put("airport|DEL", new Location("DEL",
	 * "Indira Gandhi International Airport", LocationType.airport, 28.5562,
	 * 77.1000, "Major airport in India", "DEL", LocationType.city));
	 * 
	 * }
	 */
	
	public Location save(Location location) {
        data.put(key(location.getType(), location.getCode()), location);
        return location;
    }
	 public List<Location> findAll() {
	        return new ArrayList<>(data.values());
	    }

	    public Optional<Location> findByTypeAndCode(LocationType type, String code) {
	        return Optional.ofNullable(data.get(type + "|" + code));
	    }
	    public boolean delete(LocationType type, String code) {
	      return data.remove(key(type, code)) != null;
	   }

		
	

}
