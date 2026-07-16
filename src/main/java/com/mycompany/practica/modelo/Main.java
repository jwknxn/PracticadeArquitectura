/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.practica.modelo;

import javax.swing.JOptionPane;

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
        
        //OBJETO ESTUDIANTE
        Estudiante e=new Estudiante();
        e.setNombre(JOptionPane.showInputDialog("Ingrese su nombre: "));
        e.setApellido(JOptionPane.showInputDialog("Ingrese su apellido: "));
        //pedir cedula hasta q sea correcta
        boolean cedulaValida = false;
        while (!cedulaValida) {
            String cedula = JOptionPane.showInputDialog("Ingrese su cedula: ");
            try {
                e.setCedula(cedula);
                cedulaValida = true;
            } catch (CedException ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage(), "Cedula Invalida", JOptionPane.ERROR_MESSAGE);
            }
        }
        
        //OBJETO DIRRECCION
        Direccion dir = new Direccion();
        dir.setCalle(JOptionPane.showInputDialog("Ingrese su calle: "));
        dir.setCiudad(JOptionPane.showInputDialog("Ingrese su ciudad: "));
        
        //pedir codigo postal hasta q sea un numero valido
        boolean codPostalValido = false;
        while (!codPostalValido) {
            String codPostalStr = JOptionPane.showInputDialog("Ingrese su codigo postal: ");
            try {
                dir.setCodPostal(Integer.parseInt(codPostalStr));
                codPostalValido = true;
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "El codigo postal debe ser un numero", "Codigo Postal Invalido", JOptionPane.ERROR_MESSAGE);
            }
        }
        
        dir.setPais(p);
        e.setDireccion(dir);
        System.out.println(e.toString());
        JOptionPane.showMessageDialog(null, e.toString()); 
    }
}
