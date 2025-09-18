package evaluacion;

import javax.swing.table.DefaultTableModel;

public class gestor {

	public static void main(String[] args) {
		vtnPresentacion v1 = new vtnPresentacion();
		v1.setVisible(true);

	}

	public void listarAlumnos(DefaultTableModel modelo) {
		MySQL sql = new MySQL();
		sql.listar(modelo);
		
	}
	
}
