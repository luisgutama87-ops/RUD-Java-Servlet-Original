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

@WebServlet("/editar")
public class EditarServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        MensajeDAO dao = new MensajeDAO();

        // Buscamos al usuario específico
        Usuario u = dao.buscarPorId(id);

        // Lo mandamos al JSP junto con la lista completa
        req.setAttribute("usuarioEdit", u);
        List<Usuario> lista = dao.listarUsuarios();
        req.setAttribute("misUsuarios", lista);

        req.getRequestDispatcher("index.jsp").forward(req, resp);
    }
}
