           <%@ page contentType="text/html;charset=UTF-8" language="java" %>
           <%@ page import="java.util.List" %>
           <%@ page import="com.reto.model.Usuario" %>

           <!DOCTYPE html>
           <html lang="es">
           <head>
               <meta charset="UTF-8">
               <title>Reto FullStack Completo</title>
               <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
           </head>
           <body class="bg-light">

           <div class="container mt-5">

               <div class="card shadow mb-5">
                   <div class="card-header bg-primary text-white">
                       <h3>🚀 Reto: Java + MySQL (Puerto 3307)</h3>
                   </div>
                   <div class="card-body">
                      <%-- Recuperamos el usuario a editar si es que existe --%>
                      <% Usuario uEdit = (Usuario) request.getAttribute("usuarioEdit"); %>

                      <form action="guardar" method="post">
                          <input type="hidden" name="id" value="<%= (uEdit != null) ? uEdit.getId() : 0 %>">

                          <div class="mb-3">
                              <label class="form-label">Nombre/Mensaje:</label>
                              <input type="text" name="datoUsuario" class="form-control"
                                     value="<%= (uEdit != null) ? uEdit.getNombre() : "" %>" required>
                          </div>

                          <button type="submit" class="btn <%= (uEdit != null) ? "btn-warning" : "btn-success" %>">
                              <%= (uEdit != null) ? "Actualizar Datos" : "Guardar en Base de Datos" %>
                          </button>

                          <% if(uEdit != null) { %>
                              <a href="guardar" class="btn btn-secondary">Cancelar</a>
                          <% } %>
                       </form>
                   </div>
               </div>

               <div class="card shadow">
                   <div class="card-header bg-dark text-white">
                       <h4>📊 Lista de Datos (Vienen desde MySQL)</h4>
                   </div>
                   <div class="card-body">
                       <table class="table table-striped table-hover">
                           <thead>
                               <tr>
                                   <th>ID</th>
                                   <th>Mensaje Procesado (Nombre)</th>
                                   <th>Correo (Fijo)</th>
                                   <th>Acciones</th>
                               </tr>
                           </thead>
                           <tbody>
                               <%
                                   // 🧠 ZONA JAVA: Abrimos la "mochila" (request) para sacar la lista
                                   List<Usuario> lista = (List<Usuario>) request.getAttribute("misUsuarios");

                                   // Verificamos que la lista no esté vacía para evitar errores
                                   if (lista != null) {
                                       // Hacemos un ciclo FOR (Bucle) para dibujar una fila por cada usuario
                                       for (Usuario u : lista) {
                               %>
                                           <tr>
                                               <td><%= u.getId() %></td>
                                               <td><%= u.getNombre() %></td>
                                               <td><%= u.getCorreo() %></td>
                                               <td>
                                               <a href="eliminar?id=<%= u.getId() %>" class="btn btn-danger btn-sm">
                                                           Eliminar 🗑️<a href="editar?id=<%= u.getId() %>" class="btn btn-warning btn-sm">Editar ✏️</a>
                                                       </a>
                                           </tr>
                               <%
                                       } // Cerramos el for
                                   } else {
                               %>
                                       <tr>
                                           <td colspan="3" class="text-center text-muted">
                                               No hay datos cargados. Envía un mensaje para ver la lista.
                                           </td>
                                       </tr>
                               <%
                                   } // Cerramos el if
                               %>
                           </tbody>
                       </table>
                   </div>
               </div>
           </div>

           </body>
           </html>