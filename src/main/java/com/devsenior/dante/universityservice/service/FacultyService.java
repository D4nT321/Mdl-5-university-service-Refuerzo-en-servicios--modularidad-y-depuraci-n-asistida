package com.devsenior.dante.universityservice.service;

import java.util.List;

import com.devsenior.dante.universityservice.model.Faculty;

//la intersas No tiene anotaciones @Service
public interface FacultyService {

    List<Faculty> getAll();

    Faculty getByCode(Long code);

    Faculty save(Faculty faculty);

    Faculty update(Long code, Faculty faculty);

    void delete(Long code);


}
