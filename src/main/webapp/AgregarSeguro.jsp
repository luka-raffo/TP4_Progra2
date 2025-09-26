<%@page import="dominio.Seguro"%>
<%@page import="dominio.SeguroDao"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Agregar seguro</title>
</head>
<body>
<nav>
       <a href="Inicio.jsp">Inicio</a> |
       <a href="AgregarSeguro.jsp">Agregar seguro</a> |
       <a href="ListarSeguros.jsp">Listar seguros</a>
   </nav>
<h1>Agregar Seguro</h1>
<Form method="get" action="servletSeguro">
Id Seguro: <%= request.getAttribute("proximoIdSeguro") %>
<br/>
Descripcion <input type="text" name="txtDescripcion">

<br/>
Tipo de seguro 

	<select name="tipo_seguro">
		<option value = "1">Seguro de casas</option>
		<option value = "2">Seguro de vida</option>
		<option value = "3">Seguro de motos</option>
		
	
	</select>

<br/>

Costo contratacion <input type="text" name="txtContratacion">
<br/>

Costo maximo asegurado <input type="text" name="txtCostoMaximo">

<br/>
<input type="submit" name="aceptar" value="aceptar">



</Form>


	<% 
	int filas = 0;
	
	if(request.getAttribute("cantFilas") != null){
	 filas = Integer.parseInt(request.getAttribute("cantFilas").toString());
	}
	 if(filas!=0){
		
	
%>
	<br/>
	
	
	agregado exitosamente
<%} %>
	


</body>
</html>