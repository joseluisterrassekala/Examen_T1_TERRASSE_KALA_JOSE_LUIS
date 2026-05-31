package model;

import java.sql.Connection;
import java.sql.PreparedStatement;

import entidad.Alumno;
import util.MySqlDBConexion;

public class AlumnoModel {

    public int insertaAlumno(Alumno obj) {

        int salida = -1;

        Connection conn = null;
        PreparedStatement pstm = null;

        try {

            // 1. Crear conexión
            conn = MySqlDBConexion.getConexion();

            // 2. SQL adaptado a las 8 columnas
            String sql = "INSERT INTO alumno "
                    + "(nombres, apellidos, fechaNacimiento, dni, email, colegio, estado) "
                    + "VALUES (?,?,?,?,?,?,?)";

            pstm = conn.prepareStatement(sql);

            // 3. Asignar parámetros (SIN idAlumno porque es AUTO_INCREMENT)
            pstm.setString(1, obj.getNombres());
            pstm.setString(2, obj.getApellidos());
            pstm.setString(3, obj.getFechaNacimiento()); 
            pstm.setString(4, obj.getDni());
            pstm.setString(5, obj.getEmail());
            pstm.setString(6, obj.getColegio());
            pstm.setInt(7, obj.getEstado());

            // 4. Ejecutar
            salida = pstm.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (pstm != null) pstm.close();
                if (conn != null) conn.close();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        return salida;
    }
}