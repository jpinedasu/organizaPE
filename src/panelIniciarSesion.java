import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class panelIniciarSesion extends JFrame{

	JLabel lblTitulo = new JLabel("Iniciar sesión");
	JLabel lblUsuario = new JLabel("Usuario");
	JLabel lblContra = new JLabel("Contraseña");
	JTextField txtUsuario = new JTextField(15);
	JPasswordField txtContra = new JPasswordField(15);
	JButton btnIngresar = new JButton("Iniciar sesión");

	JPanel miniPanel = new JPanel (new GridBagLayout());

	public panelIniciarSesion () {
		setSize(400,350);
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		setTitle("Inicio de sesión");

		lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));

		panelAcceso();
		setListeners();

		add(miniPanel);

		//Con Enter tambien se inicia sesion
		getRootPane().setDefaultButton(btnIngresar);

		setLocationRelativeTo(null);
		setVisible(true);
	}

	public void panelAcceso() {
		//OBJETO QUE GUARDA LAS REGLAS DE GridBagLayout
		GridBagConstraints gbl = new GridBagConstraints();
		gbl.insets = new Insets(6,10,6,10);
		gbl.gridx = 0;

		gbl.gridy = 0;
		miniPanel.add(lblTitulo, gbl);

		gbl.gridy = 1;
		miniPanel.add(lblUsuario, gbl);

		gbl.gridy = 2;
		miniPanel.add(txtUsuario, gbl);

		gbl.gridy = 3;
		miniPanel.add(lblContra, gbl);

		gbl.gridy = 4;
		miniPanel.add(txtContra, gbl);

		gbl.gridy = 5;
		gbl.insets = new Insets(18,10,6,10);
		miniPanel.add(btnIngresar, gbl);
	}

	public void setListeners() {
		btnIngresar.addActionListener(new ActionListener () {
			public void actionPerformed(ActionEvent e) {
				String nombre = txtUsuario.getText().trim();
				String contra = new String(txtContra.getPassword());

				if (nombre.isEmpty() || contra.isEmpty()) {
					JOptionPane.showMessageDialog(panelIniciarSesion.this, "Ingresa tu usuario y tu contraseña");
					return;
				}

				if (Usuario.iniciarSesion(nombre, contra)) {
					//Se abre la aplicacion y se cierran las ventanas de inicio
					Frame[] anteriores = Frame.getFrames();
					Main_Interfaz.abrirApp();
					for (Frame f : anteriores) {
						f.dispose();
					}
				} else {
					//No se dice cual de los dos datos fallo
					JOptionPane.showMessageDialog(panelIniciarSesion.this,
							"Usuario o contraseña incorrectos", "Alerta", JOptionPane.WARNING_MESSAGE);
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
