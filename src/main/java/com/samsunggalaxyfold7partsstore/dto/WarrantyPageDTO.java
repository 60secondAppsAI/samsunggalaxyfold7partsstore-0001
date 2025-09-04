package com.samsunggalaxyfold7partsstore.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class WarrantyPageDTO {

	private Integer page = 0;
	private Long totalElements = 0L;

	private List<WarrantyDTO> warrantys;
}





