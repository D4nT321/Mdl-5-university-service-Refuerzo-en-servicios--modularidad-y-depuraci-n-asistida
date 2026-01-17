package com.devsenior.dante.universityservice.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devsenior.dante.universityservice.model.CreateProgramRequest;
import com.devsenior.dante.universityservice.model.Program;
import com.devsenior.dante.universityservice.service.ProgramService;

@RestController
@RequestMapping("/api/programs")
public class ProgramController { //solamente REST - perdio el full
    
    private final ProgramService programService;

    public ProgramController(ProgramService programService) {
        this.programService = programService;
    }

    @GetMapping("/faculty/{code}") //No hace parte del parametro - No cumple con la condicion estarndar de REST
    public List<Program> getAllByFaculty(@PathVariable Long code) {
        return programService.getAllByFaculty(code);
    }

    @GetMapping("/{code}")
    public Program getByCode(@PathVariable Long code) {
        return programService.getByCode(code);
    }

    @PostMapping
    public Program create(@RequestBody CreateProgramRequest program) {
        return programService.create(program);
    }

    @PutMapping("/{code}")
    public Program update(@PathVariable Long code, @RequestBody Program program) {
        return programService.update(code, program);
    }

    @PatchMapping("/{code}/{action}")
    public Program modifyActive(@PathVariable Long code, @PathVariable String action) {
        return programService.modifyActive(code, action);
    }

}
