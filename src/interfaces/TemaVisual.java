package interfaces;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.Window;
import java.util.prefs.Preferences;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSlider;
import javax.swing.JToggleButton;
import javax.swing.JViewport;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.text.JTextComponent;

public final class TemaVisual {

    private static final Preferences PREFERENCIAS = Preferences.userNodeForPackage(TemaVisual.class);
    private static final Color FONDO_PREDETERMINADO = new Color(242, 245, 250);
    private static final Color ACENTO_PREDETERMINADO = new Color(53, 105, 168);
    private static final String CLAVE_FUENTE = "temaVisualFuenteOriginal";

    private static Color colorFondo = new Color(
        PREFERENCIAS.getInt("colorFondo", FONDO_PREDETERMINADO.getRGB()), true
    );
    private static Color colorAcento = new Color(
        PREFERENCIAS.getInt("colorAcento", ACENTO_PREDETERMINADO.getRGB()), true
    );
    private static int tamanoTexto = PREFERENCIAS.getInt("tamanoTexto", 1);

    private TemaVisual() {
    }

    public static void aplicar(Window ventana) {
        if (ventana == null) {
            return;
        }
        ventana.setBackground(colorFondo);
        if (ventana instanceof javax.swing.RootPaneContainer) {
            Container contenido = ((javax.swing.RootPaneContainer) ventana).getContentPane();
            contenido.setBackground(colorFondo);
            aplicarComponentes(contenido);
        }
    }

    public static void aplicar(Component componente) {
        if (componente == null) {
            return;
        }
        aplicarComponente(componente);
        if (componente instanceof Container) {
            for (Component hijo : ((Container) componente).getComponents()) {
                aplicar(hijo);
            }
        }
    }

    private static void aplicarComponentes(Container contenedor) {
        for (Component componente : contenedor.getComponents()) {
            aplicar(componente);
        }
    }

    private static void aplicarComponente(Component componente) {
        Color fondo = colorFondo;
        Color texto = obtenerColorTexto();
        Color textoCampo = obtenerColorTextoCampo();
        Color campo = obtenerColorCampo();

        if (componente instanceof JComponent) {
            JComponent swing = (JComponent) componente;
            Font original = (Font) swing.getClientProperty(CLAVE_FUENTE);
            if (original == null) {
                original = componente.getFont();
                if (original != null) {
                    swing.putClientProperty(CLAVE_FUENTE, original);
                }
            }
            if (original != null) {
                componente.setFont(original.deriveFont(original.getSize2D() * escalaTexto()));
            }

            if (swing.getBorder() instanceof TitledBorder) {
                ((TitledBorder) swing.getBorder()).setTitleColor(texto);
            }
        }

        if (componente instanceof JButton) {
            aplicarBoton((JButton) componente);
        } else if (componente instanceof JToggleButton) {
            componente.setBackground(fondo);
            componente.setForeground(texto);
            ((JToggleButton) componente).setFocusPainted(false);
        } else if (componente instanceof JPanel || componente instanceof JViewport) {
            componente.setBackground(fondo);
            if (componente instanceof JPanel) {
                ((JPanel) componente).setOpaque(true);
            }
        } else if (componente instanceof JScrollPane) {
            JScrollPane scroll = (JScrollPane) componente;
            scroll.setBackground(fondo);
            scroll.getViewport().setBackground(fondo);
        } else if (componente instanceof JTextComponent) {
            JTextComponent campoTexto = (JTextComponent) componente;
            campoTexto.setBackground(campo);
            campoTexto.setForeground(textoCampo);
            campoTexto.setCaretColor(colorAcento);
            campoTexto.setSelectionColor(colorAcento);
            campoTexto.setSelectedTextColor(colorContraste(colorAcento));
        } else if (componente instanceof JComboBox) {
            componente.setBackground(campo);
            componente.setForeground(textoCampo);
        } else if (componente instanceof JList) {
            JList<?> lista = (JList<?>) componente;
            lista.setBackground(campo);
            lista.setForeground(textoCampo);
            lista.setSelectionBackground(colorAcento);
            lista.setSelectionForeground(colorContraste(colorAcento));
        } else if (componente instanceof JLabel) {
            componente.setForeground(texto);
        } else if (componente instanceof JSlider) {
            componente.setBackground(fondo);
            componente.setForeground(texto);
        }
    }

    private static void aplicarBoton(JButton boton) {
        boton.setBackground(colorAcento);
        boton.setForeground(colorContraste(colorAcento));
        boton.setFocusPainted(false);
        boton.setContentAreaFilled(true);
        boton.setOpaque(true);
        boton.setBorder(new EmptyBorder(8, 12, 8, 12));
        boton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        if (boton.getClientProperty("temaVisualEventos") == null) {
            boton.addMouseListener(new java.awt.event.MouseAdapter() {
                @Override
                public void mouseEntered(java.awt.event.MouseEvent e) {
                    boton.setBackground(mezclar(colorAcento, Color.WHITE, 0.14f));
                }

                @Override
                public void mouseExited(java.awt.event.MouseEvent e) {
                    boton.setBackground(colorAcento);
                }
            });
            boton.putClientProperty("temaVisualEventos", Boolean.TRUE);
        }
    }

    public static void mostrarPersonalizacion(Window propietario) {
        JDialog dialogo = new JDialog(
            propietario instanceof Frame ? (Frame) propietario : null,
            "Personalizar apariencia",
            true
        );
        dialogo.setSize(460, 330);
        dialogo.setResizable(false);
        dialogo.setLocationRelativeTo(propietario);
        dialogo.setLayout(new BorderLayout(15, 15));

        Color[] fondoElegido = {colorFondo};
        Color[] acentoElegido = {colorAcento};

        JLabel titulo = new JLabel("Personaliza OrganizaPE", SwingConstants.CENTER);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 20));
        JLabel descripcion = new JLabel(
            "Ajusta los colores y el tamaño del texto.",
            SwingConstants.CENTER
        );

        JPanel encabezado = new JPanel(new GridLayout(2, 1, 4, 4));
        encabezado.add(titulo);
        encabezado.add(descripcion);
        encabezado.setBorder(new EmptyBorder(16, 16, 4, 16));

        JPanel opciones = new JPanel(new GridLayout(3, 2, 12, 14));
        opciones.setBorder(new EmptyBorder(12, 24, 12, 24));

        JPanel muestraFondo = new JPanel();
        muestraFondo.setPreferredSize(new Dimension(42, 25));
        muestraFondo.setBackground(fondoElegido[0]);
        muestraFondo.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        JButton elegirFondo = new JButton("Cambiar color");

        JPanel muestraAcento = new JPanel();
        muestraAcento.setPreferredSize(new Dimension(42, 25));
        muestraAcento.setBackground(acentoElegido[0]);
        muestraAcento.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        JButton elegirAcento = new JButton("Cambiar color");

        JComboBox<String> tamano = new JComboBox<>(
            new String[]{"Pequeño", "Normal", "Grande"}
        );
        tamano.setSelectedIndex(Math.max(0, Math.min(2, tamanoTexto)));

        JPanel selectorFondo = new JPanel(new BorderLayout(8, 0));
        selectorFondo.add(muestraFondo, BorderLayout.WEST);
        selectorFondo.add(elegirFondo, BorderLayout.CENTER);
        JPanel selectorAcento = new JPanel(new BorderLayout(8, 0));
        selectorAcento.add(muestraAcento, BorderLayout.WEST);
        selectorAcento.add(elegirAcento, BorderLayout.CENTER);

        opciones.add(new JLabel("Color de fondo"));
        opciones.add(selectorFondo);
        opciones.add(new JLabel("Color de acento"));
        opciones.add(selectorAcento);
        opciones.add(new JLabel("Tamaño del texto"));
        opciones.add(tamano);

        elegirFondo.addActionListener(e -> {
            Color seleccionado = javax.swing.JColorChooser.showDialog(
                dialogo, "Selecciona el color de fondo", fondoElegido[0]
            );
            if (seleccionado != null) {
                fondoElegido[0] = seleccionado;
                muestraFondo.setBackground(seleccionado);
                muestraFondo.repaint();
            }
        });

        elegirAcento.addActionListener(e -> {
            Color seleccionado = javax.swing.JColorChooser.showDialog(
                dialogo, "Selecciona el color de acento", acentoElegido[0]
            );
            if (seleccionado != null) {
                acentoElegido[0] = seleccionado;
                muestraAcento.setBackground(seleccionado);
                muestraAcento.repaint();
            }
        });

        JButton restablecer = new JButton("Restablecer");
        JButton cancelar = new JButton("Cancelar");
        JButton guardar = new JButton("Guardar cambios");

        restablecer.addActionListener(e -> {
            fondoElegido[0] = FONDO_PREDETERMINADO;
            acentoElegido[0] = ACENTO_PREDETERMINADO;
            tamano.setSelectedIndex(1);
            muestraFondo.setBackground(fondoElegido[0]);
            muestraAcento.setBackground(acentoElegido[0]);
        });

        cancelar.addActionListener(e -> dialogo.dispose());
        guardar.addActionListener(e -> {
            colorFondo = fondoElegido[0];
            colorAcento = acentoElegido[0];
            tamanoTexto = tamano.getSelectedIndex();
            guardarPreferencias();
            actualizarVentanas();
            dialogo.dispose();
        });

        JPanel acciones = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 8, 10));
        acciones.add(restablecer);
        acciones.add(cancelar);
        acciones.add(guardar);
        acciones.setBorder(new EmptyBorder(0, 12, 8, 12));

        dialogo.add(encabezado, BorderLayout.NORTH);
        dialogo.add(opciones, BorderLayout.CENTER);
        dialogo.add(acciones, BorderLayout.SOUTH);

        aplicar(dialogo);
        muestraFondo.setBackground(fondoElegido[0]);
        muestraAcento.setBackground(acentoElegido[0]);
        dialogo.setVisible(true);
    }

    private static void guardarPreferencias() {
        PREFERENCIAS.putInt("colorFondo", colorFondo.getRGB());
        PREFERENCIAS.putInt("colorAcento", colorAcento.getRGB());
        PREFERENCIAS.putInt("tamanoTexto", tamanoTexto);
    }

    private static void actualizarVentanas() {
        for (Window ventana : Window.getWindows()) {
            if (ventana.isDisplayable()) {
                aplicar(ventana);
                ventana.repaint();
            }
        }
    }

    private static float escalaTexto() {
        if (tamanoTexto == 0) {
            return 0.92f;
        }
        if (tamanoTexto == 2) {
            return 1.12f;
        }
        return 1.0f;
    }

    private static Color obtenerColorCampo() {
        return mezclar(colorFondo, Color.WHITE, 0.92f);
    }

    private static Color obtenerColorTexto() {
        return esOscuro(colorFondo)
            ? new Color(245, 247, 250)
            : new Color(38, 49, 65);
    }

    private static Color obtenerColorTextoCampo() {
        return new Color(38, 49, 65);
    }

    private static Color colorContraste(Color color) {
        return esOscuro(color) ? Color.WHITE : new Color(25, 35, 48);
    }

    private static boolean esOscuro(Color color) {
        double luminancia = (0.299 * color.getRed())
            + (0.587 * color.getGreen())
            + (0.114 * color.getBlue());
        return luminancia < 145;
    }

    private static Color mezclar(Color base, Color otro, float proporcion) {
        float restante = 1.0f - proporcion;
        int rojo = Math.round(base.getRed() * restante + otro.getRed() * proporcion);
        int verde = Math.round(base.getGreen() * restante + otro.getGreen() * proporcion);
        int azul = Math.round(base.getBlue() * restante + otro.getBlue() * proporcion);
        return new Color(rojo, verde, azul);
    }
}
