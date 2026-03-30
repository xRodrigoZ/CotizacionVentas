/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mx.global.project.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

/**
 *
 * @author rodrigo
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class LoginDto {

    public LoginDto(String token, String cveVendor) {
        this.token = token;
        this.cveVendor = cveVendor;
    }
    
    
    private String cveVendor;
    private String nombre;
    private String uuid;
    private String token;
    private Double comi;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public String getCveVendor() {
        return cveVendor;
    }

    public void setCveVendor(String cveVendor) {
        this.cveVendor = cveVendor;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public Double getComi() {
        return comi;
    }

    public void setComi(Double comi) {
        this.comi = comi;
    }

}
