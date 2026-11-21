import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Color;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
public class MenuDeOpciones extends JFrame{
	
	JButton addTarea = new JButton ("Nueva Tarea");
	JButton borrarTarea = new JButton ("Borrar Tarea");
	JButton addRecordatorio = new JButton ("Recordatorio");
	JButton personalizar = new JButton ("Personalizar");
	JButton cambiarCuenta = new JButton ("Cambiar de Cuenta");
	JButton cerrarSesion = new JButton ("Cerrar Sesion");
	
	JPanel panelContenedor = new JPanel ();
	
	JButton [] botones = {
			addTarea,
            borrarTarea,
            addRecordatorio,
            personalizar,
            cambiarCuenta,
            cerrarSesion
    };
	
	public MenuDeOpciones () {
		setSize(500,600);
		setLayout(new BorderLayout());
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		setTamBtn();
		
		setElements();
		
		panelContenedor.setBorder(
			    BorderFactory.createCompoundBorder(
			        BorderFactory.createMatteBorder(0, 0, 0, 2, Color.GRAY),
			        new EmptyBorder(15, 15, 15, 15)
			    )
			);
		
		setVisible(true);
	}
	
	public void setTamBtn() {
		Dimension btnTam = new Dimension(180,40);
		
		
		for (JButton btn: botones) {
			btn.setPreferredSize(btnTam);
			btn.setMinimumSize(btnTam);
	        btn.setMaximumSize(btnTam);
		}
	}
	
	
	public void setElements() {
		panelContenedor.setLayout(new BoxLayout(panelContenedor, BoxLayout.Y_AXIS));
		
		panelContenedor.add(addTarea);
		panelContenedor.add(Box.createVerticalStrut(10));
		panelContenedor.add(borrarTarea);
		panelContenedor.add(Box.createVerticalStrut(10));
		panelContenedor.add(addRecordatorio);
		panelContenedor.add(Box.createVerticalStrut(10));
		panelContenedor.add(personalizar);
		panelContenedor.add(Box.createVerticalStrut(10));
		
		panelContenedor.add(Box.createVerticalGlue());
		panelContenedor.add(cambiarCuenta);
		panelContenedor.add(cerrarSesion);
		
		add(panelContenedor, BorderLayout.WEST);
		
	}
}
