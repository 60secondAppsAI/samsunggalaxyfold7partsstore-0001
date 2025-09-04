package com.samsunggalaxyfold7partsstore.dto;

import java.sql.Timestamp;
import java.time.Year;
import java.sql.Date;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class OperatingSystemSearchDTO {

	private Integer page = 0;
	private Integer size;
	private String sortBy;
	private String sortOrder;
	private String searchQuery;

	private Integer operatingSystemId;
	
	private String name;
	
	private String version;
	
	private Integer phoneId;
	
}
