package com.projectoperations.model;

public class Location {
	
	
	private String code;
	private String name;
	private LocationType type;
	private Double latitude;
	private Double longitude;
	private String decription;
	private String parentCode;
	private LocationType parentType;
	
	public Location() {
	
	}

	public Location(String code, String name, LocationType type, Double latitude, Double longitude, String decription,
			String parentCode, LocationType parentType) {
		super();
		this.code = code;
		this.name = name;
		this.type = type;
		this.latitude = latitude;
		this.longitude = longitude;
		this.decription = decription;
		this.parentCode = parentCode;
		this.parentType = parentType;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public LocationType getType() {
		return type;
	}

	public void setType(LocationType type) {
		this.type = type;
	}

	public Double getLatitude() {
		return latitude;
	}

	public void setLatitude(Double latitude) {
		this.latitude = latitude;
	}

	public Double getLongitude() {
		return longitude;
	}

	public void setLongitude(Double longitude) {
		this.longitude = longitude;
	}

	public String getDecription() {
		return decription;
	}

	public void setDecription(String decription) {
		this.decription = decription;
	}

	public String getParentCode() {
		return parentCode;
	}

	public void setParentCode(String parentCode) {
		this.parentCode = parentCode;
	}

	public LocationType getParentType() {
		return parentType;
	}

	public void setParentType(LocationType parentType) {
		this.parentType = parentType;
	}
	
}


