package com.samsunggalaxyfold7partsstore.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.Date;
import java.util.List;
import java.sql.Timestamp;
import java.time.Year;
import jakarta.persistence.Transient;



@Entity
@Table(name="chipsets")
@Getter @Setter @NoArgsConstructor
public class Chipset {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
  	@Column(name="chipset_id")
	private Integer chipsetId;
    
  	@Column(name="model")
	private String model;
    
  	@Column(name="manufacturer")
	private String manufacturer;
    
  	@Column(name="phone_id")
	private Integer phoneId;
    
	




}
