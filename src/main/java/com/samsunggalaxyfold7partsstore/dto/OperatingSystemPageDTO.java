package com.samsunggalaxyfold7partsstore.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class OperatingSystemPageDTO {

	private Integer page = 0;
	private Long totalElements = 0L;

	private List<OperatingSystemDTO> operatingSystems;
}





