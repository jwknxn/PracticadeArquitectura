/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import com.mycompany.practica.modelo.Pais;
import com.mycompany.practica.modelo.Direccion;
import com.mycompany.practica.modelo.Persona;
import controlador.ConexionBDD;
import controlador.PaisCtrl;
import javax.swing.JOptionPane;

/**
 *
 * @author Justin
 */
public class Main {
    public static void main(String[] args) {
        
        //OBJETO PAIS
//        Pais p = new Pais();
//        p.setCapital("Quito");
//        p.setNombre("Ecuador");
//     //OBJETO DIRECCION
//        DIreccion d=new DIreccion();
//        d.setCalle("Bolívar");
//        d.setCiudad("Ibarra");
//        d.setCoDpostal(100100);
//        d.setPais(p);
//        System.out.println(d.toString());

        PaisCtrl controlador = new PaisCtrl();
        controlador.imprimirPaises();
    }
//
//        //ESTUDIANTES
//        Estudiante e = new Estudiante();
//        e.setNombre(JOptionPane.showInputDialog("Ingrese su nombre"));
//        e.setApellido(JOptionPane.showInputDialog("Ingrese su apellido"));
//        int cedula = 0;
//        boolean cedulaValida = false;
//        while (!cedulaValida) {
//          try { String inputCedula = JOptionPane.showInputDialog("Ingrese su cedula");
//           if (inputCedula == null) {
//           break;}
//                cedula = Integer.parseInt(inputCedula);
//                if (e.validarCedulaEcuatoriana(inputCedula)) {
//                    cedulaValida = true;}
//                else {JOptionPane.showMessageDialog(null, "Cedula Invalida");}
//    }
//          catch (NumberFormatException error) {JOptionPane.showMessageDialog(null, "Solo se permiten numeros ");
//            }
//        }
//        e.setCedula(cedula);
//        DIreccion dir = new DIreccion();
//        dir.setCalle(JOptionPane.showInputDialog("Ingrese su direccion"));
//        dir.setCiudad(JOptionPane.showInputDialog("Ingrese la ciudad en la que vive"));
//
//        try {
//            dir.setCoDpostal(Integer.parseInt(JOptionPane.showInputDialog("Ingrese su codigo postal")));
//        } catch (NumberFormatException error) { JOptionPane.showMessageDialog(null, "Solo se permiten números.");
//            dir.setCoDpostal(0);
//        }
//
//        dir.setPais(p);
//        e.setDireccion(dir);
//        JOptionPane.showMessageDialog(null, e.toString());
//        System.out.println(e.toString());
        // ConexionBDD prueba = new ConexionBDD();
        // prueba.conectar ();
//
//        Pais p = new Pais();
//        p.setCapital(JOptionPane.showInputDialog("Ingrese el capital del pais"));
//        p.setNombre(JOptionPane.showInputDialog("Ingrese el nombbre de la capital"));
//
//      PaisControlador pa1=new PaisControlador();
//        pa1.insertarPais(p);
}
