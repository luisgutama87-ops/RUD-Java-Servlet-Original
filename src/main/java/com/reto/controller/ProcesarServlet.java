package com.reto.controller;

import com.reto.dao.MensajeDAO;
import com.reto.model.Usuario;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/guardar")
public class ProcesarServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 1. LEER LOS DATOS
        int id = Integer.parseInt(req.getParameter("id"));
        String textoRecibido = req.getParameter("datoUsuario");

        MensajeDAO dao = new MensajeDAO();

        // 2. DECIDIR: ¿Es nuevo o es edición?
        if (id == 0) {
            dao.guardarMensaje(textoRecibido);
        } else {
            Usuario uActualizado = new Usuario(id, "JAVA-EDIT: " + textoRecibido, "correo@editado.com");
            dao.actualizar(uActualizado);
        }

        // 3. FINALIZAR
        resp.sendRedirect("guardar");
    } // Aquí se cierra el doPost correctamente

    // Agregamos esto para que si entras directo a la URL, también cargue la lista
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        MensajeDAO dao = new MensajeDAO();
        List<Usuario> listaCompleta = dao.listarUsuarios();
        req.setAttribute("misUsuarios", listaCompleta);
        req.getRequestDispatcher("index.jsp").forward(req, resp);
    }

} // Esta es la ÚNICA llave que debe cerrar la clase al final