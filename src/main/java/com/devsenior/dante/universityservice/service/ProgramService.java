package com.devsenior.dante.universityservice.service;

import java.util.List;

import com.devsenior.dante.universityservice.model.CreateProgramRequest;
import com.devsenior.dante.universityservice.model.Program;

public interface ProgramService {

    List<Program> getAllByFaculty(Long code);
       
    Program getByCode(Long code);

    Program create(CreateProgramRequest program);

    Program update(Long code, Program program);

    Program modifyActive(Long code, String action);

}
