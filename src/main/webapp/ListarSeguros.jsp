<%@page import="dominio.Seguro"%>
<%@page import = "java.util.ArrayList"%>
	
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Listar Seguros</title>
</head>
<body>
<nav>
       <a href="Inicio.jsp">Inicio</a> |
       <a href="AgregarSeguro.jsp">Agregar seguro</a> |
       <a href="ListarSeguros.jsp">Listar seguros</a>
   </nav>
<form method="get" action="ServletListarSeguro">
    <label for="tipo">Filtrar por tipo de seguro:</label>
    <select name="tipo" id="tipo">
    <option value="">--Todos--</option>
    <option value="1">Seguro de casas</option>
    <option value="2">Seguro de vida</option>
    <option value="3">Seguro de motos</option>
</select>
    <input type="submit" value="Filtrar">
</form>

<%	

	ArrayList<Seguro> listaSeguros = null;
	if(request.getAttribute("lSeguros") !=null){
		listaSeguros = (ArrayList<Seguro>) request.getAttribute("lSeguros");
		
	

%>

<table border="1">
  <tr>
    <th>ID</th>
    <th>Descripcion seguro</th>
    <th>TipoSeguro</th>
    <th>Costo contratacion</th>
    <th>Costo maximo asegurado</th>
  </tr>

   <% for (Seguro seg : listaSeguros) { %>
    <tr>
      <td><%= seg.getIdSeguro() %></td>
      <td><%= seg.getDescripcion() %></td>
      <td>
        <%
          String tipoTexto = "";
          switch(seg.getIdTipo()) {
            case 1:
              tipoTexto = "Seguro de casas";
              break;
            case 2:
              tipoTexto = "Seguro de vida";
              break;
            case 3:
              tipoTexto = "Seguro de motos";
              break;
            default:
              tipoTexto = "Tipo desconocido";
          }
        %>
        <%= tipoTexto %>
      </td>
      <td><%= seg.getCostoContratacion() %></td>
      <td><%= seg.getCostoAsegurado() %></td>
    </tr>
  <% } %>
</table>

<% } else { %>
  <p>No hay seguros para mostrar.</p>
<% } %>
</body>
</html>