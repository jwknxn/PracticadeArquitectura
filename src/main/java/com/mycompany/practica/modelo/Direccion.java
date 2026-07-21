/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.practica.modelo;

/**
 *
 * @author Justin
 */
public class Direccion {
    private int idDireccion;
    private String calle;
    private String ciudad;
    private String coDpostal;
    private Pais pais;

    public Direccion() {
    }

    public Direccion(int idDireccion, String calle, String ciudad,
            String coDpostal, Pais pais) {

        this.idDireccion = idDireccion;
        this.calle = calle;
        this.ciudad = ciudad;
        this.coDpostal = coDpostal;
        this.pais = pais;
    }

    public int getIdDireccion() {
        return idDireccion;
    }

    public void setIdDireccion(int idDireccion) {
        this.idDireccion = idDireccion;
    }

    public String getCalle() {
        return calle;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getCoDpostal() {
        return coDpostal;
    }

    public void setCoDpostal(String coDpostal) {
        this.coDpostal = coDpostal;
    }

    public Pais getPais() {
        return pais;
    }

    public void setPais(Pais pais) {
        this.pais = pais;
    }

    @Override
    public String toString() {
        return calle;
    }
}
