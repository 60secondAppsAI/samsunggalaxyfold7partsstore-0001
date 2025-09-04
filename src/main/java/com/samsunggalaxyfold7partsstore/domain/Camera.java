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
@Table(name="cameras")
@Getter @Setter @NoArgsConstructor
public class Camera {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
  	@Column(name="camera_id")
	private Integer cameraId;
    
  	@Column(name="megapixels")
	private int megapixels;
    
  	@Column(name="type")
	private String type;
    
  	@Column(name="phone_id")
	private Integer phoneId;
    
	




}
