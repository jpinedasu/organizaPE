import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Collections;
import javax.swing.*;

public class MenuDePendientes extends JFrame{
	JLabel msgpendientes = new JLabel("Pendientes");
	JComboBox<String> selectCurso = new JComboBox<> ();
	JLabel msgCursos = new JLabel("Cursos a elegir");
	JPanel panelPrinc = new JPanel(new GridLayout(1,2,5,5));
	JPanel panelDerecha = new JPanel(new FlowLayout());
	JPanel panelIzquierda = new JPanel(new BorderLayout(5,5));
	
	ButtonGroup ShowTask = new ButtonGroup();
	
	JRadioButton pendiente = new JRadioButton("Falta por Completar");
	JRadioButton terminado = new JRadioButton("Tarea Terminada :)");
	JRadioButton vencida = new JRadioButton("Vencidas");

	private GestorTarea gestor;
	private ArrayList<Tarea> tareasMostradas = new ArrayList<>();
	DefaultListModel<String> modeloLista = new DefaultListModel<>();
	JList<String> listaTareas = new JList<>(modeloLista);
	JButton btnCompletar = new JButton("Marcar como completada");
	
	//Evita que al llenar el combo de cursos se dispare el filtro
	private boolean cargandoCursos = false;
	
	//Constructor sobrecargado: sin gestor crea uno vacio
	public MenuDePendientes() {
		this(new GestorTarea());
	}
	
	public MenuDePendientes(GestorTarea gestor) {
		this.gestor = gestor;
		if (Usuario.getActual() != null) {
			setTitle("Tareas de " + Usuario.getActual().getNombre());
		} else {
			setTitle("Tareas");
		}
		setSize(600,500);
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		
		setElementsDerecha();
		setElementsIzquierda();
		
		panelPrinc.add(panelIzquierda);
		panelPrinc.add(panelDerecha);
		
		add(panelPrinc);
		
		setListeners();
		pendiente.setSelected(true);
		refrescar();
		
		setVisible(true);
	}
	
	private void setElementsIzquierda() {
		panelIzquierda.add(msgpendientes, BorderLayout.NORTH);
		panelIzquierda.add(new JScrollPane(listaTareas), BorderLayout.CENTER);
	}

	public void setElementsDerecha() {
		panelDerecha.add(msgCursos);
		panelDerecha.add(selectCurso);
		
		ShowTask.add(pendiente);
		ShowTask.add(terminado);
		ShowTask.add(vencida);
		
		panelDerecha.add(pendiente);
		panelDerecha.add(terminado);
		panelDerecha.add(vencida);
		panelDerecha.add(btnCompletar);
		
	}
	
	//Listeners: al cambiar el curso o el tipo de tarea se vuelve a llenar la lista
	private void setListeners() {
		ActionListener filtro = new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (!cargandoCursos) {
					refrescar();
				}
			}
		};
		selectCurso.addActionListener(filtro);
		pendiente.addActionListener(filtro);
		terminado.addActionListener(filtro);
		vencida.addActionListener(filtro);
		
		btnCompletar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int pos = listaTareas.getSelectedIndex();
				if (pos == -1) {
					JOptionPane.showMessageDialog(MenuDePendientes.this, "Selecciona una tarea de la lista");
				} else {
					tareasMostradas.get(pos).marcarCompletada();
					gestor.guardarTareas();
					//Actualiza esta ventana y las demas que muestran tareas
					Main_Interfaz.refrescarVentanas();
				}
			}
		});
	}
	
	//Llena el combo con los cursos distintos de las tareas del usuario (cualquier curso)
	private void actualizarCursos() {
		ArrayList<String> nombres = new ArrayList<>();
		for (Estado est : Estado.values()) {
			for (Tarea t : gestor.filtrar(est, null, Usuario.getActual())) {
				String c = t.getCurso().getMateria();
				boolean repetido = false;
				for (String n : nombres) {
					if (n.equalsIgnoreCase(c)) {
						repetido = true;
					}
				}
				if (!repetido) {
					nombres.add(c);
				}
			}
		}
		Collections.sort(nombres);
		
		//Si la lista no cambio, no se toca el combo
		boolean igual = selectCurso.getItemCount() == nombres.size() + 1;
		for (int i = 0; igual && i < nombres.size(); i++) {
			if (!selectCurso.getItemAt(i + 1).equals(nombres.get(i))) {
				igual = false;
			}
		}
		if (igual) {
			return;
		}
		
		String elegido = null;
		if (selectCurso.getSelectedIndex() > 0) {
			elegido = (String) selectCurso.getSelectedItem();
		}
		
		cargandoCursos = true;
		selectCurso.removeAllItems();
		selectCurso.addItem("- - -Cursos- - -");
		for (String n : nombres) {
			selectCurso.addItem(n);
		}
		if (elegido != null) {
			selectCurso.setSelectedItem(elegido); //si ya no existe, queda en "Cursos"
		}
		cargandoCursos = false;
	}
	
	//Pide al gestor las tareas segun el estado y el curso elegidos y las muestra en la lista
	public void refrescar() {
		gestor.actualizarTareas();
		actualizarCursos();
		
		Estado estado = Estado.NO_COMPLETADO;
		String titulo = "Pendientes";
		if (terminado.isSelected()) {
			estado = Estado.COMPLETADO;
			titulo = "Terminadas";
		} else if (vencida.isSelected()) {
			estado = Estado.PASADO;
			titulo = "Vencidas";
		}
		
		String curso = null;
		if (selectCurso.getSelectedIndex() > 0) {
			curso = (String) selectCurso.getSelectedItem();
		}
		
		//Solo las tareas del usuario que inicio sesion 
		tareasMostradas = gestor.filtrar(estado, curso, Usuario.getActual());
		modeloLista.clear();
		for (Tarea t : tareasMostradas) {
			modeloLista.addElement(t.resumen());
		}
		msgpendientes.setText(titulo + " (" + tareasMostradas.size() + ")");
	}
	
}
