/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import com.mycompany.practica.modelo.Direccion;
import com.mycompany.practica.modelo.Pais;
import controlador.DireccionCtrl;
import controlador.PaisCtrl;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author Justin
 */
public class Main {
    public static void main(String[] args) {

        PaisCtrl paisCtrl = new PaisCtrl();
        DireccionCtrl direccionCtrl = new DireccionCtrl();

        boolean salir = false;

        while (!salir) {

            String[] menuPrincipal = {
                "CRUD País",
                "CRUD Dirección",
                "Salir"
            };

            int opcion = JOptionPane.showOptionDialog(
                    null,
                    "Seleccione un módulo",
                    "MENÚ PRINCIPAL",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    null,
                    menuPrincipal,
                    menuPrincipal[0]
            );


            switch (opcion) {


                // ================= CRUD PAIS =================
                case 0 -> {

                    boolean volver = false;

                    while (!volver) {


                        String[] opcionesPais = {
                            "Crear País",
                            "Ver Países",
                            "Actualizar País",
                            "Eliminar País",
                            "Volver"
                        };


                        int seleccion = JOptionPane.showOptionDialog(
                                null,
                                "CRUD PAÍSES",
                                "PAÍS",
                                JOptionPane.DEFAULT_OPTION,
                                JOptionPane.QUESTION_MESSAGE,
                                null,
                                opcionesPais,
                                opcionesPais[0]
                        );


                        switch (seleccion) {


                            case 0 -> {

                                Pais p = new Pais();

                                p.setNombre(
                                        JOptionPane.showInputDialog(
                                                "Ingrese el nombre del país"
                                        )
                                );


                                p.setCapital(
                                        JOptionPane.showInputDialog(
                                                "Ingrese la capital"
                                        )
                                );


                                paisCtrl.insertarPais(p);

                            }


                            case 1 -> {


                                ArrayList<String[]> lista =
                                        paisCtrl.obtenerPaises();


                                StringBuilder sb = new StringBuilder();


                                sb.append("===== PAÍSES =====\n\n");


                                for (String[] pais : lista) {


                                    sb.append("ID: ")
                                            .append(pais[0])
                                            .append("\nNombre: ")
                                            .append(pais[1])
                                            .append("\nCapital: ")
                                            .append(pais[2])
                                            .append("\n\n");

                                }


                                JOptionPane.showMessageDialog(
                                        null,
                                        sb.toString()
                                );


                            }


                            case 2 -> paisCtrl.actualizarPais();


                            case 3 -> paisCtrl.eliminarPais();


                            default -> volver = true;


                        }

                    }

                }



                // ================= CRUD DIRECCION =================
                case 1 -> {


                    boolean volver = false;


                    while (!volver) {


                        String[] opcionesDireccion = {
                            "Crear Dirección",
                            "Ver Direcciones",
                            "Actualizar Dirección",
                            "Eliminar Dirección",
                            "Volver"
                        };


                        int seleccion = JOptionPane.showOptionDialog(
                                null,
                                "CRUD DIRECCIÓN",
                                "DIRECCIÓN",
                                JOptionPane.DEFAULT_OPTION,
                                JOptionPane.QUESTION_MESSAGE,
                                null,
                                opcionesDireccion,
                                opcionesDireccion[0]
                        );



                        switch (seleccion) {



                            case 0 -> {


                                Direccion d = new Direccion();


                                d.setCalle(
                                        JOptionPane.showInputDialog(
                                                "Ingrese la calle"
                                        )
                                );


                                d.setCiudad(
                                        JOptionPane.showInputDialog(
                                                "Ingrese la ciudad"
                                        )
                                );


                                d.setCoDpostal(
                                        JOptionPane.showInputDialog(
                                                "Ingrese el código postal"
                                        )
                                );



                                // Mostrar países con ID + nombre

                                ArrayList<String[]> listaPaises =
                                        paisCtrl.obtenerPaises();



                                Object[] opcionesPaises =
                                        new Object[listaPaises.size()];



                                for (int i = 0; i < listaPaises.size(); i++) {


                                    opcionesPaises[i] =
                                            listaPaises.get(i)[0]
                                            + " - "
                                            + listaPaises.get(i)[1];

                                }



                                String seleccionado =
                                        (String) JOptionPane.showInputDialog(
                                                null,
                                                "Seleccione el país:",
                                                "PAÍSES",
                                                JOptionPane.QUESTION_MESSAGE,
                                                null,
                                                opcionesPaises,
                                                opcionesPaises[0]
                                        );



                                if (seleccionado == null) {

                                    return;

                                }



                                int idPais =
                                        Integer.parseInt(
                                                seleccionado.split(" - ")[0]
                                        );



                                Pais p = new Pais();


                                p.setIdPais(idPais);


                                d.setPais(p);



                                direccionCtrl.insertarDireccion(d);



                            }



                            case 1 -> {


                                ArrayList<String[]> lista =
                                        direccionCtrl.obtenerDirecciones();



                                StringBuilder sb =
                                        new StringBuilder();



                                sb.append(
                                        "===== DIRECCIONES =====\n\n"
                                );



                                for (String[] dir : lista) {


                                    sb.append("ID: ")
                                            .append(dir[0])
                                            .append("\nCalle: ")
                                            .append(dir[1])
                                            .append("\nCiudad: ")
                                            .append(dir[2])
                                            .append("\nCódigo Postal: ")
                                            .append(dir[3])
                                            .append("\nID País: ")
                                            .append(dir[4])
                                            .append("\n\n");


                                }



                                JOptionPane.showMessageDialog(
                                        null,
                                        sb.toString()
                                );


                            }



                            case 2 -> direccionCtrl.actualizarDireccion();



                            case 3 -> direccionCtrl.eliminarDireccion();



                            default -> volver = true;



                        }


                    }


                }



                default -> salir = true;



            }


        }

    }
}
