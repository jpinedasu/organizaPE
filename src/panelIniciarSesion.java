import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class panelIniciarSesion extends JFrame{

	JLabel lblSelectUsu = new JLabel("Seleccione usuario");
	JPanel miniPanel = new JPanel (new GridBagLayout());
	ButtonGroup btnes = new ButtonGroup ();

	JButton btnElegir = new JButton("--Elegir--");

	//APARECEN CUANDO SE ELIGE UN USUARIO
	JLabel lblNameUsu = new JLabel();
	JLabel lblContra = new JLabel("Ingrese contraseña");
	JPasswordField txtContra = new JPasswordField(12);
	JButton btnComprobar = new JButton ("Iniciar Sesion");

	//Nombre del usuario elegido en la lista
	private String usuarioElegido = "";

	public panelIniciarSesion () {
		setSize(400,500);
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		setTitle("Seleccion de usuario para inicio de sesion");

		panelAcceso();
		setListeners();

		add(miniPanel);

		lblNameUsu.setVisible(false);
		lblContra.setVisible(false);
		txtContra.setVisible(false);
		btnComprobar.setVisible(false);

		setLocationRelativeTo(null);
		setVisible(true);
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
		miniPanel.add(lblContra, gbl);

		gbl.gridx=1;
		gbl.gridy=4;
		miniPanel.add(txtContra, gbl);

		gbl.gridx=1;
		gbl.gridy=5;
		miniPanel.add(btnComprobar, gbl);

		//Un boton de opcion por cada usuario registrado
		int fila = 0;
		for (Usuario usu : Usuario.getListaUsuarios()) {
			gbl.gridx=0;
			gbl.gridy=fila;
			gbl.anchor= GridBagConstraints.WEST;

			JRadioButton radioBtn = new JRadioButton (usu.getNombre());
			radioBtn.setActionCommand(usu.getNombre());
			btnes.add(radioBtn);

			miniPanel.add(radioBtn, gbl);
			fila++;
		}

		if (fila == 0) {
			lblSelectUsu.setText("No hay usuarios registrados");
		}
	}

	public void setListeners() {

		//Muestra el campo de contraseña del usuario elegido
		btnElegir.addActionListener(new ActionListener () {
			public void actionPerformed(ActionEvent e) {
				if (btnes.getSelection() == null) {
					JOptionPane.showMessageDialog(panelIniciarSesion.this, "Selecciona un usuario de la lista");
					return;
				}
				usuarioElegido = btnes.getSelection().getActionCommand();
				lblNameUsu.setText("Usuario: " + usuarioElegido);
				lblNameUsu.setVisible(true);
				lblContra.setVisible(true);
				txtContra.setVisible(true);
				btnComprobar.setVisible(true);
			}
		});

		//Comprueba la contraseña del usuario elegido
		btnComprobar.addActionListener(new ActionListener () {
			public void actionPerformed(ActionEvent e) {
				String contra = new String(txtContra.getPassword());

				if (Usuario.iniciarSesion(usuarioElegido, contra)) {
					//Se abre la aplicacion y se cierran las ventanas de inicio
					Frame[] anteriores = Frame.getFrames();
					Main_Interfaz.abrirApp();
					for (Frame f : anteriores) {
						f.dispose();
					}
				} else {
					JOptionPane.showMessageDialog(panelIniciarSesion.this,
							"Contraseña Incorrecta", "Alerta", JOptionPane.WARNING_MESSAGE);
					txtContra.setText("");
				}
			}
		});
	}

	public static void main (String [] Args ) {
		Usuario.cargarUsuarios();
		new panelIniciarSesion();
	}

}
