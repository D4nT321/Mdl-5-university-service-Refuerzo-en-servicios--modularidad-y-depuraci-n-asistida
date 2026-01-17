package com.devsenior.dante.universityservice.model;

public class Faculty {
    
    private Long code;
    private String name;
    private String address;

    
    //constructor vacio para usarlo en el controlador
     public Faculty() {
    }

    //constructor con parametros
    public Faculty(Long code, String name, String address) {
        this.code = code;
        this.name = name;
        this.address = address;
    }

   

    //getters and setters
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

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    


    
    

}
