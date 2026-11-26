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
    JPasswordField contraseña = new JPasswordField(10);
    JButton enviar = new JButton("Ingresar");
    JPanel panel = new JPanel();

    public sesion_usuario() {
        setTitle("Registro de usuario");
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
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void setListeners() {
        enviar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nombre = nameUsu.getText().trim();
                String contra = new String(contraseña.getPassword());
                if (nombre.isEmpty() || contra.isEmpty()) {
                    JOptionPane.showMessageDialog(null,
                            "Completa todos los campos.");
                    return;
                }
                boolean encontrado = false;
                for (Usuario usu : Usuario.getListaUsuarios()) {

                    if (usu.getNombre().equalsIgnoreCase(nombre)) {
                        encontrado = true;
                        break;
                    }
                }
                if (encontrado) {
                    JOptionPane.showMessageDialog(null,
                            "Nombre de usuario ya en uso.");
                    return;
                }

                Usuario.getListaUsuarios().add(new Usuario(nombre, contra));
                try {
                    FileOutputStream createArch =
                            new FileOutputStream("src/info_Usuarios.dat");

                    ObjectOutputStream conversorArch =
                            new ObjectOutputStream(createArch);

                    conversorArch.writeObject(Usuario.getListaUsuarios());
                    conversorArch.close();
                    JOptionPane.showMessageDialog(null,
                            "Usuario registrado correctamente.");
                    nameUsu.setText("");
                    contraseña.setText("");
                } catch (IOException i) {
                    JOptionPane.showMessageDialog(null,
                            "Error al guardar: " + i.getMessage());
                }
            }
        });
    }

    public static void main(String[] Args) {
        new sesion_usuario();
    }
}