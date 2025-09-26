package servlets;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dominio.Seguro;
import dominio.SeguroDao;

/**
 * Servlet implementation class Seguro
 */
@WebServlet("/servletSeguro")
public class ServletSeguro extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ServletSeguro() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int filas = 0;
        SeguroDao seguroDao = new SeguroDao();

        if (request.getParameter("aceptar") != null) {
            String descripcion = request.getParameter("txtDescripcion");
            int tipoSeguro = Integer.parseInt(request.getParameter("tipo_seguro"));
            float costo_contratacion = Float.parseFloat(request.getParameter("txtContratacion"));
            float txtCostoMaximo = Float.parseFloat(request.getParameter("txtCostoMaximo"));

            Seguro seguro = new Seguro();
            seguro.setDescripcion(descripcion);
            seguro.setIdTipo(tipoSeguro);
            seguro.setCostoContratacion(costo_contratacion);
            seguro.setCostoAsegurado(txtCostoMaximo);

            filas = seguroDao.agregarSeguro(seguro);
        }

        // Obtener siempre el próximo ID **después de insertar o al cargar la página**
        int proximoId = seguroDao.obtenerProximoId();
        request.setAttribute("proximoIdSeguro", proximoId);
        request.setAttribute("cantFilas", filas);

        RequestDispatcher rd = request.getRequestDispatcher("/AgregarSeguro.jsp");
        rd.forward(request, response);
    }

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
			
			
		
		
	}

}
