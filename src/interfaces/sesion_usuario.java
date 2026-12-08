package interfaces;

import Clases.*;
import java.sql.SQLException;
import java.io.*;
import javax.swing.*;
import java.awt.Component;
import java.awt.HeadlessException;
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
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(28, 24, 28, 24));

        nameUsu.setMaximumSize(nameUsu.getPreferredSize());
        contraseña.setMaximumSize(contraseña.getPreferredSize());

        msgSession.setAlignmentX(Component.CENTER_ALIGNMENT);
        msgUsuario.setAlignmentX(Component.CENTER_ALIGNMENT);
        nameUsu.setAlignmentX(Component.CENTER_ALIGNMENT);
        msgContra.setAlignmentX(Component.CENTER_ALIGNMENT);
        contraseña.setAlignmentX(Component.CENTER_ALIGNMENT);
        enviar.setAlignmentX(Component.CENTER_ALIGNMENT);
        msgSession.setFont(new java.awt.Font("SansSerif", java.awt.Font.BOLD, 20));
        panel.add(Box.createVerticalStrut(12));
        panel.add(msgSession);
        panel.add(msgUsuario);
        panel.add(nameUsu);
        panel.add(msgContra);
        panel.add(contraseña);
        panel.add(enviar);
        panel.add(Box.createVerticalStrut(12));

        setListeners();

        add(panel);
        setLocationRelativeTo(null);
        TemaVisual.aplicar(this);
        setVisible(true);
    }

    public void setListeners() {

        enviar.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                String nombre = nameUsu.getText().trim();
                String contra = new String(contraseña.getPassword());

                if (nombre.isEmpty() || contra.isEmpty()) {
                    JOptionPane.showMessageDialog(
                        null,
                        "Completa todos los campos."
                    );
                    return;
                }

                // Crear el nuevo usuario
                Usuario nuevoUsuario = new Usuario(nombre, contra);

                // Registrar el usuario
                try {
                    if (!Usuario.registrar(nuevoUsuario)) {

                        JOptionPane.showMessageDialog(
                            null,
                            "El usuario ya existe o la contraseña no cumple los requisitos.\n" +
                            "La contraseña debe tener al menos 6 caracteres, una letra y un número."
                        );

                        return;
                    }
                } catch (HeadlessException | SQLException e1) {
                    System.out.print(e1.getMessage());
                }


                JOptionPane.showMessageDialog(
                    null,
                    "Usuario registrado correctamente."
                );

                nameUsu.setText("");
                contraseña.setText("");
            }
        });
    }

    public static void main(String[] Args) {

        Usuario.cargarUsuarios();

        new sesion_usuario();
    }
}
