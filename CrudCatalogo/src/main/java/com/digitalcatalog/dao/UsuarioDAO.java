package com.digitalcatalog.dao;

import com.digitalcatalog.config.Conexion;
import com.digitalcatalog.model.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UsuarioDAO {

    public Usuario validarLogin(String email, String password) {
        Usuario usuario = null;

        String sql = "SELECT * FROM Usuarios WHERE email = ? AND password = ?";

        try {
            Connection con = Conexion.getConnection();

            if (con == null) {
                System.out.println("No se pudo conectar a la base de datos.");
                return null;
            }

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                usuario = new Usuario();

                usuario.setId(rs.getInt("id"));
                usuario.setNombre(rs.getString("nombre"));
                usuario.setEmail(rs.getString("email"));
                usuario.setPassword(rs.getString("password"));
                usuario.setRol(rs.getString("rol"));

                System.out.println("Usuario encontrado: " + usuario.getNombre());
            } else {
                System.out.println("No existe usuario con esos datos.");
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Error al validar usuario: " + e.getMessage());
        }

        return usuario;
    }
}