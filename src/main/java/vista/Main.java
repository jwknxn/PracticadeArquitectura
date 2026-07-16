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
        PaisCtrl controlador = new PaisCtrl();
        boolean salir = false;

        while (!salir) {
            String[] opciones = {"Crear País", "Ver Países", "Actualizar País", "Eliminar País", "Salir"};
            int seleccion = JOptionPane.showOptionDialog(
                    null,
                    "Seleccione una operación:",
                    "CRUD PAÍSES",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    opciones,
                    opciones[0]);

            switch (seleccion) {
                case 0 -> {
                    Pais p = new Pais();
                    p.setNombre(JOptionPane.showInputDialog("Ingrese el nombre del país:"));
                    p.setCapital(JOptionPane.showInputDialog("Ingrese la capital:"));
                    controlador.insertarPais(p);
                }
                case 1 -> {
                    java.util.ArrayList<String[]> lista = controlador.obtenerPaises();
                    StringBuilder sb = new StringBuilder("---- Países registrados ----\n");
                    for (String[] pais : lista) {
                        sb.append("ID: ").append(pais[0])
                          .append(" , Nombre: ").append(pais[1])
                          .append(" , Capital: ").append(pais[2])
                          .append("\n");
                    }
                    JOptionPane.showMessageDialog(null, sb.toString());
                }
                case 2 ->
                        controlador.actualizarPais();
                case 3 ->
                        controlador.eliminarPais();
                default -> salir = true;
            }
        }
    }
}
