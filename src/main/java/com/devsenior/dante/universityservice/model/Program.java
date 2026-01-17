package com.devsenior.dante.universityservice.model;

public class Program {

    private Long code;
    private String name;
    private Faculty faculty;
    private ProgramType type;
    private Boolean active;

    // constructor vacio para usarlo en el controlador
    public Program() {
    }

    // constructor con parametros
    public Program(Long code, String name, Faculty faculty, ProgramType type, Boolean active) {
        this.code = code;
        this.name = name;
        this.faculty = faculty;
        this.type = type;
        this.active = true;
    }

    // getters and setters
    public Long getCode() {
        return code;
    }

    public void setCode(Long code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Faculty getFaculty() {
        return faculty;
    }

    public void setFaculty(Faculty faculty) {
        this.faculty = faculty;
    }

    public ProgramType getType() {
        return type;
    }

    public void setType(ProgramType type) {
        this.type = type;
    }


    public Boolean getActive() {
        return active;
    }


    public void setActive(Boolean active) {
        this.active = active;
    }



}
