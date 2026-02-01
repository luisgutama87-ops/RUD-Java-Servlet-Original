package com.reto.controller;

import com.reto.dao.MensajeDAO;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/eliminar")
public class EliminarServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        // 1. Obtener el ID que viene en la URL (ej: eliminar?id=5)
        String idStr = req.getParameter("id");

        // 2. Convertirlo a número y llamar al DAO
        if(idStr != null) {
            int id = Integer.parseInt(idStr);
            MensajeDAO dao = new MensajeDAO();
            dao.eliminar(id);
        }

        // 3. IMPORTANTE: Redirigir al Servlet principal para que recargue la lista
        // No vamos al JSP directo, vamos a "/guardar" (que tiene el doGet de listar)
        resp.sendRedirect("guardar");
    }
}
