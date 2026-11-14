import javax.swing.*;
import java.awt.*;
public class Interfaz extends JFrame{	
	JButton btnShowCompletados;
	JButton btnShowPendientes;
	JPanel orgBotones;
	JLabel pantalla;
	
	JPanel principalPanel;
	
	public Interfaz () {
		setTitle("Tareas");
		setSize(500,400);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		setLayout(new BorderLayout(2,2));
		createElements();
		
		setVisible(true);
	}

	private void createElements() {
		btnShowCompletados = new JButton("Mostrar Terminados");
		btnShowPendientes = new JButton("Mostrar Pendientes");
		orgBotones = new JPanel(new GridLayout(2, 1, 0, 5));
		principalPanel = new JPanel(new GridBagLayout());
		pantalla = new JLabel ("SHOW ELEMENTS");
		
		principalPanel.add(pantalla);
		
		orgBotones.add(btnShowCompletados);
		orgBotones.add(btnShowPendientes);
	
		add(orgBotones, BorderLayout.WEST);
		add(principalPanel, BorderLayout.CENTER);
		
	} 
	
	public static void main (String [] Args ) {
		Interfaz prueba1 = new Interfaz();
	}
	
}
