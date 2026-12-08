package interfaces;

import Clases.*;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class pagInicio extends JFrame{
	JLabel titulo = new JLabel ("BIENVENIDO A TU GESTOR DE TAREAS");
	JLabel logo = new JLabel ("OrganizaPE");
	JButton initSesion = new JButton ("Iniciar Sesión");
	JButton regUsu = new JButton ("Nuevo usuario");
	
	JPanel panelPrinc= new JPanel (new BorderLayout());
	JPanel panelCenter = new JPanel (new GridBagLayout());
	public pagInicio () {
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setSize(460,520);
		setTitle("OrganizaPE - Inicio");
		setLocationRelativeTo(null);
		
		titulo.setHorizontalAlignment(SwingConstants.CENTER);
		titulo.setBorder(BorderFactory.createEmptyBorder(24, 12, 18, 12));
		logo.setFont(new Font("SansSerif", Font.BOLD, 28));
		panelCenter.setBorder(BorderFactory.createEmptyBorder(20, 20, 30, 20));
		panelPrinc.add(titulo, BorderLayout.NORTH);
		
		panelPrinc.add(panelCenter,BorderLayout.CENTER);
		
		
		 GridBagConstraints gbc = new GridBagConstraints();
	        gbc.gridx = 0;
	        
	        //separacion vertical arriba y abajo
	        gbc.insets = new Insets(12, 0, 12, 0);
	        
	        //fila 0
	        gbc.gridy = 0;
	        panelCenter.add(logo, gbc);
	        //fila 1
	        gbc.gridy = 1;
	        panelCenter.add(initSesion, gbc);
	        //fila 2
	        gbc.gridy = 2;
	        panelCenter.add(regUsu, gbc);
	        
	        add(panelPrinc);
	        
	        listeners();
		TemaVisual.aplicar(this);
		
		setVisible(true);
	}
	
	public void listeners () {
		initSesion.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new panelIniciarSesion();
			}
		});
		
		regUsu.addActionListener(new ActionListener() {
			public void actionPerformed( ActionEvent e) {
				
			sesion_usuario sesionUsu = new sesion_usuario();
			
			sesionUsu.setVisible(true);
			
			}
			
		});
	}
	
	public static void main (String [] Args) {
		pagInicio p1 = new pagInicio();
	}
}
