import java.io.*;
import javax.swing.*;

import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class sesion_usuario extends JFrame {
    JLabel msgSession = new JLabel("Registro de nuevo usuario");
    JLabel msgUsuario = new JLabel("Ingrese usuario");
    JLabel msgContra = new JLabel("Ingrese contraseña");
    
    JTextField nameUsu = new JTextField(10);
    JTextField contraseña = new JTextField(10);
    
    JButton enviar = new JButton ("ingresar");
    
    JPanel panel = new JPanel();

    public sesion_usuario() {
        setSize(500, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        nameUsu.setMaximumSize(nameUsu.getPreferredSize());
        contraseña.setMaximumSize(contraseña.getPreferredSize());

        msgSession.setAlignmentX(Component.CENTER_ALIGNMENT);
        msgUsuario.setAlignmentX(Component.CENTER_ALIGNMENT);
        nameUsu.setAlignmentX(Component.CENTER_ALIGNMENT);
        msgContra.setAlignmentX(Component.CENTER_ALIGNMENT);
        contraseña.setAlignmentX(Component.CENTER_ALIGNMENT);
        enviar.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        panel.add(msgSession);
        panel.add(msgUsuario);
        panel.add(nameUsu);
        panel.add(msgContra);
        panel.add(contraseña);
        panel.add(enviar);
        
        setListeners();
        
        add(panel);
        setVisible(true);
    }
    
//FileoutputStream
//objectoutputStream  
	public void setListeners() {
	    enviar.addActionListener(new ActionListener() {

	        public void actionPerformed(ActionEvent e) {
	        	boolean encontrado = true;
	        	String nombre = nameUsu.getText();
	        	
	        		for (Usuario usu: Usuario.getListaUsuarios()) {

	        			if (usu.getNombre().equals(nombre)) {
	        				
	        				JOptionPane.showMessageDialog(null, "Nombre ya en uso");
		        			encontrado = false;
		        			break;
	        			}
	        			
	        		}
	        		
	        		
	        		if (encontrado) {
	        		Usuario.getListaUsuarios().add(new Usuario(nameUsu.getText(),contraseña.getText()));
	        		
		        		try {
			        		
			       	FileOutputStream createArch = new FileOutputStream ("src/info_Usuarios.dat");
			        	ObjectOutputStream conversorArch = new ObjectOutputStream(createArch);
			   		conversorArch.writeObject(usuario.getListaUsuarios());
			        		
			   		conversorArch.close();
			        	}
			        		
			   		catch (IOException i) {
	        			System.out.println("error: "+ i.getMessage());
		     		}
		        		
	        		}
	        		
	        		
	        }
	    });
	}

    public static void main(String[] Args) {
        sesion_usuario ses = new sesion_usuario();
    }
}




