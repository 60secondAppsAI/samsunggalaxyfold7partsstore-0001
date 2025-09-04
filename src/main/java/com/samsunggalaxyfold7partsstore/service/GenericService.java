package com.samsunggalaxyfold7partsstore.service;

import com.samsunggalaxyfold7partsstore.dao.GenericDAO;

public interface GenericService<T, ID> {

    abstract GenericDAO<T, ID> getDAO();

    T getById(Integer id) ;

}