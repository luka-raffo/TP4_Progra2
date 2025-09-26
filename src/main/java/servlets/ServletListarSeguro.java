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
 * Servlet implementation class ServletListarSeguro
 */
@WebServlet("/ServletListarSeguro")
public class ServletListarSeguro extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ServletListarSeguro() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        SeguroDao sg = new SeguroDao();

        // Leer el parámetro del filtro
        String tipoParam = request.getParameter("tipo");
        ArrayList<Seguro> lSeguros;

        if(tipoParam != null && !tipoParam.isEmpty()) {
            int tipo = Integer.parseInt(tipoParam);
            lSeguros = sg.obtenerSegurosPorTipo(tipo);
        } else {
            lSeguros = sg.obtenerTodosLosSeguros();
        }

        request.setAttribute("lSeguros", lSeguros);
        request.setAttribute("tipoSeleccionado", tipoParam); // para que quede seleccionado en el JSP
        RequestDispatcher rd = request.getRequestDispatcher("/ListarSeguros.jsp");
        rd.forward(request, response);
    }

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
