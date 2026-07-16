/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.practica.modelo;

/**
 *
 * @author Justin
 */
public class Persona implements Humano {
    private String nombre;
    private String apellido;
    private String cedula;
    private Direccion direccion;
    public Persona() {
    }
    public Persona(String nombre, String apellido, String cedula, Direccion direccion) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.cedula = cedula;
        this.direccion = direccion;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getApellido() {
        return apellido;
    }
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
    public String getCedula() {
        return cedula;
    }
    public void setCedula(String cedula)throws CedException {
        validar(cedula);
        this.cedula = cedula;
    }
    public Direccion getDireccion() {
        return direccion;
    }
    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }
    @Override
    public String toString() {
        return "Persona{" + "nombre=" + nombre + ", apellido=" + apellido + ", cedula=" + cedula + ", direccion=" + direccion + '}';
    }
    
    @Override
    public void identificacion() {
        System.out.println("Clase Persona");
    }
    
   
    //VALIDAR LA CEDULA 
    public boolean validar(String cedula) throws CedException {
 
        if (cedula == null || cedula.isEmpty()) {
            throw new CedException("La cedula no puede estar vacia");
        }
 
        //SOLO PERMITA NUMEROS
        if (!cedula.matches("\\d+")) {
            throw new CedException("Solo se permiten numeros");
        }
 
        // QUE TENGA 10 NUMEROS
        if (cedula.length() != 10) {
            throw new CedException("La cedula debe tener 10 digitos");
        }
 
        //CODIGO DE LA PROVINCIA DEL 01 AL 24
        int provincia = Integer.parseInt(cedula.substring(0, 2));
        if (provincia < 1 || provincia > 24) {
            throw new CedException("El codigo de la provincia no es valido");
        }
 
        //EL TERCER DIGITO SEA MENOR A 6
        int tercerDigito = Character.getNumericValue(cedula.charAt(2));
        if (tercerDigito >= 6) {
            throw new CedException("El tercer digito no corresponde a una persona nomal");
        }
 
        //ALGORITMO MODULO DE 10
        int[] coeficientes = {2, 1, 2, 1, 2, 1, 2, 1, 2};
        int suma = 0;
 
        for (int i = 0; i < 9; i++) {
            int digito = Character.getNumericValue(cedula.charAt(i)) * coeficientes[i];
            if (digito > 9) {
                digito -= 9;
            }
            suma += digito;
        }
 
        int digitoVerificador = Character.getNumericValue(cedula.charAt(9));
        int residuo = suma % 10;
        int resultado = (residuo == 0) ? 0 : 10 - residuo;
 
        if (resultado != digitoVerificador) {
            throw new CedException("La cedula no es valida");
        }
 
        return true;
    }
}
