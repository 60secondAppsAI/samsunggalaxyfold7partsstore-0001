package com.samsunggalaxyfold7partsstore.dto;

import java.sql.Timestamp;
import java.time.Year;
import java.sql.Date;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class CameraSearchDTO {

	private Integer page = 0;
	private Integer size;
	private String sortBy;
	private String sortOrder;
	private String searchQuery;

	private Integer cameraId;
	
	private int megapixels;
	
	private String type;
	
	private Integer phoneId;
	
}
