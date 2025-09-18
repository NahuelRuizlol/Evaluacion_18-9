package evaluacion;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;
import javax.swing.table.*;

public class vtnPresentacion extends JFrame{

	public vtnPresentacion() {
		
		this.setTitle("Evaluacion Hola mundo");
		this.setLayout(new BorderLayout());
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		this.setSize(800, 600);
		
		String[] fila = {"id", "producto", "precio"};
		
		gestor logica = new gestor();
		JButton boton = new JButton("Listar");
		DefaultTableModel modelo = new DefaultTableModel(null, fila);
		JTable tabla = new JTable(modelo);
		JScrollPane scroll = new JScrollPane(tabla);
		
		
		
		boton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				logica.listarAlumnos(modelo);
			}
		});
		
		this.add(boton, BorderLayout.NORTH);
		this.add(scroll, BorderLayout.CENTER);
	}

	}

