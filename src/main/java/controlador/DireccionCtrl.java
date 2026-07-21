/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import com.mycompany.practica.modelo.Direccion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import java.util.ArrayList;

/**
 *
 * @author Justin
 */
public class DireccionCtrl {
    // INSTANCIAR LA CONEXIÓN A LA BASE DE DATOS
    ConexionBDD conectar = new ConexionBDD();

    // CLASE QUE ME PERMITE CONECTARME A MYSQL
    Connection conectado = (Connection) conectar.conectar();

    // EJECUTAR SENTENCIAS SQL
    PreparedStatement ejecutar;

    // OBTENER RESULTADOS
    ResultSet resultado;

    // INSERTAR DIRECCIÓN
    public void insertarDireccion(Direccion d) {

        try {

            String sentenciaSQL = "INSERT INTO direccion(calle,ciudad,codPostal,idPais) values("
                    + "'" + d.getCalle() + "',"
                    + "'" + d.getCiudad() + "',"
                    + "'" + d.getCoDpostal() + "',"
                    + "'" + d.getPais().getIdPais() + "');";

            ejecutar = conectado.prepareCall(sentenciaSQL);

            int res = ejecutar.executeUpdate();

            if (res > 0) {

                JOptionPane.showMessageDialog(null,
                        "Dirección creada con éxito");

                ejecutar.close();

            } else {

                JOptionPane.showMessageDialog(null,
                        "La dirección no ha sido creada.");

            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(null,
                    "Comuniquese con el Administrador para solicitar ayuda");

            System.out.println("---------------" + e);

        }

    }

    // OBTENER DIRECCIONES
    public ArrayList<String[]> obtenerDirecciones() {

        ArrayList<String[]> registros = new ArrayList<>();

        try {

            String sentenciaSQL = "SELECT * FROM direccion;";

            ejecutar = conectado.prepareCall(sentenciaSQL);

            ResultSet res = ejecutar.executeQuery();

            while (res.next()) {

                String[] direccion = new String[5];

                direccion[0] = res.getInt("idDireccion") + "";
                direccion[1] = res.getString("calle");
                direccion[2] = res.getString("ciudad");
                direccion[3] = res.getString("codPostal");
                direccion[4] = res.getInt("idPais") + "";

                registros.add(direccion);

            }

            ejecutar.close();

            return registros;

        } catch (SQLException e) {

            System.out.println("------" + e);

        }

        return registros;

    }

    public void imprimirDirecciones() {

        for (String[] direccion : obtenerDirecciones()) {

            System.out.println(" " + direccion[1]);

        }

    }
    
    // ACTUALIZAR DIRECCIÓN
    public void actualizarDireccion() {

        try {

            ArrayList<String[]> registros = new ArrayList<>();

            ejecutar = conectado.prepareCall("SELECT * FROM direccion");

            ResultSet res = ejecutar.executeQuery();

            while (res.next()) {

                String[] direccion = new String[5];

                direccion[0] = res.getInt("idDireccion") + "";
                direccion[1] = res.getString("calle");
                direccion[2] = res.getString("ciudad");
                direccion[3] = res.getString("codPostal");
                direccion[4] = res.getInt("idPais") + "";

                registros.add(direccion);

            }

            Object[] opciones = new Object[registros.size()];

            for (int i = 0; i < registros.size(); i++) {

                opciones[i] = registros.get(i)[0] + " - " + registros.get(i)[1];

            }

            String seleccionado = (String) JOptionPane.showInputDialog(
                    null,
                    "Seleccione la dirección a actualizar:",
                    "ACTUALIZAR DIRECCIÓN",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    opciones,
                    opciones[0]);

            if (seleccionado == null) {
                return;
            }

            int idSeleccionado = Integer.parseInt(seleccionado.split(" - ")[0]);

            String nuevaCalle = JOptionPane.showInputDialog("Ingrese la nueva calle:");
            String nuevaCiudad = JOptionPane.showInputDialog("Ingrese la nueva ciudad:");
            String nuevoCodigo = JOptionPane.showInputDialog("Ingrese el nuevo código postal:");
            String nuevoPais = JOptionPane.showInputDialog("Ingrese el ID del país:");

            PreparedStatement stmtUpdate = conectado.prepareStatement(
                    "UPDATE direccion SET calle=?, ciudad=?, codPostal=?, idPais=? WHERE idDireccion=?");

            stmtUpdate.setString(1, nuevaCalle);
            stmtUpdate.setString(2, nuevaCiudad);
            stmtUpdate.setString(3, nuevoCodigo);
            stmtUpdate.setInt(4, Integer.parseInt(nuevoPais));
            stmtUpdate.setInt(5, idSeleccionado);
            
            PreparedStatement reiniciar = conectado.prepareStatement("ALTER TABLE direccion AUTO_INCREMENT = 1");reiniciar.execute();

            int resultado = stmtUpdate.executeUpdate();

            if (resultado > 0) {

                JOptionPane.showMessageDialog(null,
                        "Dirección actualizada con éxito.");

            } else {

                JOptionPane.showMessageDialog(null,
                        "No se pudo actualizar la dirección.");

            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(null,
                    "Comuniquese con el Administrador para solicitar ayuda");

            System.out.println("ACTUALIZAR ERROR: " + e);

        }

    }
    
    // ELIMINAR DIRECCIÓN
    public void eliminarDireccion() {

        try {

            ArrayList<String[]> registros = new ArrayList<>();

            String sentenciaSQL = "SELECT idDireccion, calle FROM direccion";

            ejecutar = conectado.prepareCall(sentenciaSQL);

            ResultSet res = ejecutar.executeQuery();

            while (res.next()) {

                String[] direccion = new String[2];

                direccion[0] = res.getInt("idDireccion") + "";
                direccion[1] = res.getString("calle");

                registros.add(direccion);

            }

            Object[] opciones = new Object[registros.size()];

            for (int i = 0; i < registros.size(); i++) {

                opciones[i] = registros.get(i)[0] + " - " + registros.get(i)[1];

            }

            String seleccionado = (String) JOptionPane.showInputDialog(
                    null,
                    "Seleccione la dirección a eliminar:",
                    "ELIMINAR DIRECCIÓN",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    opciones,
                    opciones[0]);

            if (seleccionado == null) {
                return;
            }

            int idSeleccionado = Integer.parseInt(seleccionado.split(" - ")[0]);

            int confirmacion = JOptionPane.showConfirmDialog(
                    null,
                    "¿Está seguro que desea eliminar esta dirección?",
                    "Confirmar eliminación",
                    JOptionPane.YES_NO_OPTION);

            if (confirmacion != JOptionPane.YES_OPTION) {
                return;
            }

            String sqlDelete = "DELETE FROM direccion WHERE idDireccion = ?";

            try (PreparedStatement stmtDelete = conectado.prepareStatement(sqlDelete)) {

                stmtDelete.setInt(1, idSeleccionado);

                int resultado = stmtDelete.executeUpdate();

                if (resultado > 0) {

                    JOptionPane.showMessageDialog(null,
                            "Dirección eliminada con éxito.");

                } else {

                    JOptionPane.showMessageDialog(null,
                            "No se pudo eliminar la dirección.");

                }

            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(null,
                    "Comuniquese con el Administrador para solicitar ayuda");

            System.out.println("ELIMINAR ERROR: " + e);

        }

    }
}
