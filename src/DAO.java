import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DAO {
	public ResultSet ObtenerDatos() throws SQLException{
		String url="jdbc:mysql://localhost/streamflix";
		String user="root";
		String password="";
		
		Connection cn = DriverManager.getConnection(url, user, password);
        String consulta = "SELECT p.categoria, p.pais, h.gusto FROM historial_usuario_1 h JOIN peliculas p ON h.id_pelicula = p.id;";
		PreparedStatement ps=cn.prepareStatement(consulta);
		ResultSet rs=ps.executeQuery();
		return rs;
	}
}
