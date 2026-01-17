package com.devsenior.dante.universityservice.controller;

import java.util.List;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devsenior.dante.universityservice.model.Faculty;
import com.devsenior.dante.universityservice.service.FacultyService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/faculties") 
public class FacultyController { //RESTful
    //si es GET: va consultar, si es POST: va crear, sies PUT: va modificar, si es DELETE: va eliminar
    
    private final FacultyService service;

    //Constructor
    public FacultyController(FacultyService service) {
        this.service = service;
    }

    //Creamos Metodos
    //Facultades
    @GetMapping
    public List<Faculty> getAllFaculties() {
        return service.getAll();
    }

    //Facultad por codigo
    @GetMapping("/{code}")
    public Faculty getByCode(@PathVariable Long code) {
        return service.getByCode(code);
    }

    //Facultad por codigo y id
    @PostMapping
    public Faculty create(@RequestBody Faculty faculty) {
        return service.save(faculty);
    }

    //Facultad por codigo y id
    @PutMapping("/{id}")
    public Faculty modify(@PathVariable Long code, @RequestBody Faculty faculty) {
        return service.update(code, faculty);
    }

    //delet 
    @DeleteMapping("/{code}")
    public void delete(@PathVariable Long code) {
        service.delete(code);
    }

}
