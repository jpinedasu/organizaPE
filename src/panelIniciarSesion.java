import javax.swing.*;

import java.awt.*;
import java.awt.event.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.util.ArrayList;

public class panelIniciarSesion extends JFrame{
	
	
	JLabel lblSelectUsu = new JLabel("Seleccione usuario");
	JPanel miniPanel = new JPanel (new GridBagLayout()); 
	ButtonGroup btnes = new ButtonGroup ();
	
	//ACCION DEL BOTON ELEGIR
	JButton btnElegir= new JButton("--Elegir--") {
		
		{
		addActionListener(new ActionListener () 
		
		{	
			public void actionPerformed( ActionEvent e ) {
				lblNameUsu.setVisible(true);
				contraseña.setVisible(true);
				btnComprobar.setVisible(true);
				
				String name = btnes.getSelection().getActionCommand();
				lblNameUsu.setText("Usuario: "+name);
			}
				
		});
			
		}
	};
	
	//APARECERAN POR ACCION DEL BOTON
	JLabel lblNameUsu = new JLabel();
	
	//COMPROBAR SI LA CONTRASEÑA ES CORRECTA
	JButton btnComprobar = new JButton ("Iniciar Sesion");  {
		 btnComprobar.addActionListener( new ActionListener  () {
			 public void actionPerformed (ActionEvent e) {
			       ArrayList<usuario> contraUsu =readArray() ;
			       boolean valido = false;
			       
			       for ( usuario  usu : contraUsu) {
			    	   		if ( usu.getContrasena().equals(contraseña.getText())) {
			    	   			valido =true;
			    	   		}
			       }
			       
			       if (valido==true ) {
			    	   //AÑADIR METODO PARA REDIRECCIONAR AL PANEL DEL TAREAS CUANDO LA 
			    	   //CONTRASEÑA SEA CORRECTA
			       }
			       
			       else {
			    	   JOptionPane.showMessageDialog (  
			    			   	null,                       
			    			    "Contraseña Incorrecta",       
			    	            "Alerta",                      
			    	            JOptionPane.WARNING_MESSAGE    
			    	        );
			       }
			       
			 }
			 
		 });
	}
	
	
	//PLACEHOLDER DE LA CONTRASEÑA
	JTextField contraseña = new JTextField(12); {
		String placeholder = "Ingrese Contraseña";
		contraseña.setText(placeholder);		
		contraseña.setVisible(false);
		
		contraseña.addFocusListener(new FocusAdapter () {
			
			public void focusGained(FocusEvent e) {
				if (contraseña.getText().equals(placeholder)) {
					contraseña.setText("");
					
				}
			}
		
			public void focusLost (FocusEvent e) {
				if (contraseña.getText().isEmpty()) {
					contraseña.setText(placeholder);
				}
			}				
			
		});
	
	}
	
	
	public panelIniciarSesion () {
		setSize(400,500);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setTitle("Seleccion de usuario para inicio de sesion");
		
		panelAcceso();
		
		add(miniPanel);
		setVisible(true);
		
		
		lblNameUsu.setVisible(false);
		contraseña.setVisible(false);
		btnComprobar.setVisible(false);		
		
	}
	
	
	public void panelAcceso() {
	//OBJETO QUE GUARDA LAS REGLAS DE GridBagLayout
		GridBagConstraints gbl = new GridBagConstraints();
		gbl.insets = new Insets(4,8,4,8); 
				
		gbl.gridx=1; 
		gbl.gridy=0;
		gbl.anchor= GridBagConstraints.WEST;
		
		miniPanel.add(lblSelectUsu,gbl);
		
		gbl.gridx=1;
		gbl.gridy=1;
		gbl.anchor= GridBagConstraints.EAST;
		
		miniPanel.add(btnElegir,gbl);
		
		gbl.gridx=1;
		gbl.gridy=2;
		miniPanel.add(lblNameUsu, gbl);
				
		gbl.gridx=1;
		gbl.gridy=3;
		miniPanel.add(contraseña, gbl);
		
		gbl.gridx=1;
		gbl.gridy=4;
		miniPanel.add(btnComprobar, gbl);
		
		
		int fila =0;
		for (usuario usu : readArray()) {
			gbl.gridx=0;
			gbl.gridy=fila; 
			gbl.anchor= GridBagConstraints.WEST;
			
			JRadioButton radioBtn = new JRadioButton (usu.getNombre());
			btnes.add(radioBtn);
			
			miniPanel.add(radioBtn, gbl);
			fila++;
			
			radioBtn.setActionCommand(usu.getNombre());
		}
		
		
	}
	
	public ArrayList<usuario> readArray() {
		
		ArrayList<usuario> listaUsuarios= new ArrayList<>();
		
		try {
		FileInputStream fileR = new FileInputStream("src/info_Usuarios.dat");
		ObjectInputStream lector = new ObjectInputStream(fileR);
		
		listaUsuarios = (ArrayList<usuario>) lector.readObject();
		
		lector.close();
		fileR.close();
		}
		catch (IOException | ClassNotFoundException e) {
			System.out.println("ERROR: "+ e.getMessage());
		}
		
		return listaUsuarios;
		
	}
	
	public static void main (String [] Args ) {
		panelIniciarSesion prueba = new panelIniciarSesion();
	}
	
}




