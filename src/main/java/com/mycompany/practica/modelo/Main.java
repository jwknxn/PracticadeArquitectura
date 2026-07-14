/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.practica.modelo;

/**
 *
 * @author Justin
 */
public class Main {
    public static void main(String[] args) {
        
        //OBJETO PAIS
        Pais p=new Pais();
        p.setNombre("Ecuador");
        p.setCapital("Quito");
        
        //OBJETO DIRECCION
        Direccion d = new Direccion();
        d.setCalle("Argentina");
        d.setCiudad("Ibarra");
        d.setCodPostal(100104);
        d.setPais(p);
        System.out.print(d.toString());  
    }
}
