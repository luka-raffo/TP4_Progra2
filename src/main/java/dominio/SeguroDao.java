package dominio;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;



public class SeguroDao {
	
	private String host= "jdbc:mysql://localhost:3307/"; //cambiar a 3306 yo lotengo en 3307
	private String user = "root";
	private String pass= "root";
	private String dbName= "segurosgroup";
	
	
	public SeguroDao() {
	
	}
	
	
	public int agregarSeguro(Seguro seg) {
		String query = "INSERT INTO Seguros (descripcion, idTipo, costoContratacion, costoAsegurado) VALUES ('"
			    + seg.getDescripcion() + "', '"
			    + seg.getIdTipo() + "', "
			    + seg.getCostoContratacion() + ", "
			    + seg.getCostoAsegurado()+ ")";
		
		Connection cn = null;
		
		int filas = 0;
		
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			cn = DriverManager.getConnection(host+dbName,user,pass);
			Statement st = cn.createStatement();
			filas = st.executeUpdate(query);
			System.out.println("correecto");
		
		}catch(Exception e) {
			
			e.printStackTrace();
		
			System.out.println("no correcto");
		
		}
		
		
		return filas;
	}
	

public ArrayList <Seguro>obtenerTodosLosSeguros(){
	
	Connection cn = null;
	
	ArrayList<Seguro> lseguros = new ArrayList<Seguro>();
	
	String query = "SELECT * FROM seguros";
	
	try
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		cn = DriverManager.getConnection(host+dbName,user,pass);
		Statement st = cn.createStatement();
		ResultSet re = st.executeQuery(query);
		while(re.next()) {
			Seguro seguro = new Seguro();
			seguro.setIdSeguro(re.getInt("idSeguro"));
			seguro.setDescripcion(re.getString("descripcion"));
			seguro.setIdTipo(re.getInt("idTipo"));
			seguro.setCostoContratacion(re.getFloat("costoContratacion"));
			seguro.setCostoAsegurado(re.getFloat("costoAsegurado"));
			lseguros.add(seguro);
		}
		
	
	}catch(Exception e) {
		
		e.printStackTrace();
	
		System.out.println("no correcto");
	
	}
	return lseguros;
}

public ArrayList<Seguro> obtenerSegurosPorTipo(int idTipo) {
    ArrayList<Seguro> lseguros = new ArrayList<>();
    String query = "SELECT * FROM seguros WHERE idTipo = ?";
    try{
    	Class.forName("com.mysql.cj.jdbc.Driver");
    }catch(Exception e) {
        e.printStackTrace();
    }
    try (Connection cn = DriverManager.getConnection(host+dbName,user,pass);
         PreparedStatement ps = cn.prepareStatement(query)) {
    	

        ps.setInt(1, idTipo);
        ResultSet re = ps.executeQuery();

        while(re.next()) {
            Seguro seguro = new Seguro();
            seguro.setIdSeguro(re.getInt("idSeguro"));
            seguro.setDescripcion(re.getString("descripcion"));
            seguro.setIdTipo(re.getInt("idTipo"));
            seguro.setCostoContratacion(re.getFloat("costoContratacion"));
            seguro.setCostoAsegurado(re.getFloat("costoAsegurado"));
            lseguros.add(seguro);
        }
    } catch(Exception e) {
        e.printStackTrace();
        System.out.println("Error al obtener seguros por tipo");
    }

    return lseguros;
}
	
public int obtenerProximoId() {
    int id = 0;
    String sql = "SELECT AUTO_INCREMENT FROM INFORMATION_SCHEMA.TABLES " +
                 "WHERE TABLE_SCHEMA = 'segurosgroup' AND TABLE_NAME = 'seguros'"; // cuidado con el nombre 'seguros'
    try {
        Class.forName("com.mysql.cj.jdbc.Driver");
        try (Connection con = DriverManager.getConnection(host+dbName,user,pass);
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            if (rs.next()) {
                id = rs.getInt("AUTO_INCREMENT");
            }
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    System.out.println("el Id es"+id);
    
    return id;
}


	
}
