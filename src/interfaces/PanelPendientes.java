package interfaces;

import Clases.*;

import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.border.TitledBorder;

//Panel que muestra cada tarea pendiente en su propio cuadro de texto, dentro de una barra de desplazamiento
public class PanelPendientes extends JPanel {

    private ListaTarjetas lista = new ListaTarjetas();
    private JScrollPane scroll;
    private TitledBorder titulo;
    private JLabel mensajeMotivacional = new JLabel();

    public PanelPendientes() {
        setLayout(new BorderLayout());

        titulo = BorderFactory.createTitledBorder("Tareas por completar");
        setBorder(titulo);

        scroll = new JScrollPane(lista);
        scroll.setBorder(null);
        scroll.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scroll.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);

        add(scroll, BorderLayout.CENTER);

        String[] mensajes = {
            "Cada pequeño avance te acerca a tu objetivo.",
            "No tienes que hacerlo todo hoy, solo empezar.",
            "La constancia convierte los esfuerzos en logros.",
            "Organiza tu tiempo, alcanza tus metas.",
            "Un paso a la vez también es avanzar.",
            "Tu esfuerzo de hoy construye tus logros de mañana.",
            "Nunca subestimes el poder de ser constante.",
            "Las grandes metas comienzan con pequeñas acciones."
        };

        int indice = (int) (Math.random() * mensajes.length);

        mensajeMotivacional.setText(
            "<html><div style='text-align:center; width:360px;'>“"
            + mensajes[indice] + "”</div></html>"
        );

        mensajeMotivacional.setHorizontalAlignment(SwingConstants.CENTER);
        mensajeMotivacional.setFont(
            new Font("SansSerif", Font.BOLD | Font.ITALIC, 17)
        );

        JPanel panelMensaje = new JPanel(new BorderLayout());

        panelMensaje.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, Color.LIGHT_GRAY),
                BorderFactory.createEmptyBorder(22, 20, 25, 20)
            )
        );

        panelMensaje.add(mensajeMotivacional, BorderLayout.CENTER);

        add(panelMensaje, BorderLayout.SOUTH);
    }

    //Crea un cuadro de texto por cada tarea
    public void mostrar(ArrayList<Tarea> pendientes) {
        lista.removeAll();

        if (pendientes.isEmpty()) {
            lista.add(crearCuadro("No tienes tareas pendientes. ¡Buen trabajo!", Color.GRAY));
        } else {
            for (Tarea tarea : pendientes) {
                lista.add(crearCuadro(textoDe(tarea), colorDe(tarea.getPrioridad())));
            }
        }

        titulo.setTitle("Tareas por completar (" + pendientes.size() + ")");
        TemaVisual.aplicar(lista);
        lista.revalidate();
        lista.repaint();
        repaint();
        scroll.getVerticalScrollBar().setValue(0);
    }

    //Texto de una tarea en 3 lineas
    private String textoDe(Tarea t) {
        Fecha_Final f = t.getFechaFinal();
        String fecha = String.format("%02d/%02d/%04d", f.getDia(), f.getMes(), f.getAno());
        //En el formulario el titulo es el curso, asi que se muestra la descripcion
        String detalle = t.getDescripcion().isEmpty() ? t.getTitulo() : t.getDescripcion();
        return t.getCurso().getMateria() + "  (Prioridad " + t.getPrioridad() + ")\n"
                + detalle + "\n"
                + "Vence: " + fecha;
    }

    //Barra de color a la izquierda segun la prioridad
    private Color colorDe(Prioridad p) {
        if (p == Prioridad.ALTA) {
            return new Color(200, 60, 60);
        }
        if (p == Prioridad.MEDIA) {
            return new Color(230, 160, 30);
        }
        return new Color(60, 160, 80);
    }

    //Un cuadro de texto (no editable) con borde, para una tarea
    private JTextArea crearCuadro(String texto, Color colorBarra) {
        JTextArea cuadro = new JTextArea(texto);
        cuadro.setEditable(false);
        cuadro.setFocusable(false);
        cuadro.setLineWrap(true);
        cuadro.setWrapStyleWord(true);
        cuadro.setFont(new Font("SansSerif", Font.PLAIN, 14));
        cuadro.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.LIGHT_GRAY),
            BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 6, 0, 0, colorBarra),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
            )
        ));
        return cuadro;
    }

    //Lista vertical de cuadros: cada uno ocupa todo el ancho, con su alto segun el texto,
    //y 10 px de espacio entre ellos. Se adapta al ancho de la ventana.
    private class ListaTarjetas extends JPanel implements Scrollable {

        private static final int ESPACIO = 10;

        public ListaTarjetas() {
            setLayout(null); //las posiciones las calcula doLayout()
            setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        }

        //Alto que necesita un cuadro para un ancho dado (el texto se acomoda a ese ancho)
        private int altoDe(Component c, int ancho) {
            c.setSize(ancho, Short.MAX_VALUE);
            return c.getPreferredSize().height;
        }

        public void doLayout() {
            Insets in = getInsets();
            int ancho = getWidth() - in.left - in.right;
            int y = in.top;
            for (Component c : getComponents()) {
                int alto = altoDe(c, ancho);
                c.setBounds(in.left, y, ancho, alto);
                y += alto + ESPACIO;
            }
        }

        public Dimension getPreferredSize() {
            Insets in = getInsets();
            int anchoTotal = (getParent() != null && getParent().getWidth() > 0) ? getParent().getWidth() : 400;
            int ancho = anchoTotal - in.left - in.right;
            int alto = in.top + in.bottom;
            for (Component c : getComponents()) {
                alto += altoDe(c, ancho) + ESPACIO;
            }
            return new Dimension(anchoTotal, alto);
        }

        // sigue el ancho de la ventana y baja con la barra
        public Dimension getPreferredScrollableViewportSize() {
            return getPreferredSize();
        }
        public int getScrollableUnitIncrement(Rectangle visible, int orientation, int direction) {
            return 20;
        }
        public int getScrollableBlockIncrement(Rectangle visible, int orientation, int direction) {
            return visible.height - 20;
        }
        public boolean getScrollableTracksViewportWidth() {
            return true;
        }
        public boolean getScrollableTracksViewportHeight() {
            return false;
        }
    }
}
