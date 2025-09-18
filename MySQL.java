package evaluacion;
import java.sql.*;
import javax.sql.*;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
public class MySQL {

	private final String URL = "jdbc:mysql://23.111.185.242/program1_avanzada?useSSL=false";
	private final String USR = "program1_estudiantes";
	private final String PSS = "estudiantesarrayanes";
	
	private Connection getConnection() throws SQLException{
		return DriverManager.getConnection(URL, USR, PSS);
	}
	
	public void listar (DefaultTableModel modelo) {
		
		String sentencia = "SELECT  id, producto, precio FROM productos";
		
		try {
			Connection conexion = getConnection();
			PreparedStatement declaracionSQL = conexion.prepareStatement(sentencia);
			ResultSet rs = declaracionSQL.executeQuery();
			
			
			while(rs.next()) {
				
				Object[] fila = {
					rs.getString(1),
					rs.getString(2),
					rs.getInt(3),
				};
				modelo.addRow(fila);
				
			}
			
		}catch(Exception e){
			
			JOptionPane.showMessageDialog(null, "Error " + e.getMessage());
			
		} finally {
			System.out.println("Proceso realizado o fallados");
		}
	}
	
}

