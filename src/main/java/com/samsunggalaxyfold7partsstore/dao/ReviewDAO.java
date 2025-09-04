package com.samsunggalaxyfold7partsstore.dao;

import java.util.List;

import com.samsunggalaxyfold7partsstore.dao.GenericDAO;
import com.samsunggalaxyfold7partsstore.domain.Review;





public interface ReviewDAO extends GenericDAO<Review, Integer> {
  
	List<Review> findAll();
	






}


