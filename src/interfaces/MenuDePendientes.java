package interfaces;

import Clases.*;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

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
		panelPrinc.setBorder(new EmptyBorder(16, 16, 16, 16));
		
		panelPrinc.add(panelIzquierda);
		panelPrinc.add(panelDerecha);
		
		add(panelPrinc);
		
		setListeners();
		pendiente.setSelected(true);
		refrescar();
		TemaVisual.aplicar(this);

		setLocationRelativeTo(null);
		setVisible(true);
	}
	
	private void setElementsIzquierda() {
		panelIzquierda.add(msgpendientes, BorderLayout.NORTH);
		panelIzquierda.add(new JScrollPane(listaTareas), BorderLayout.CENTER);
	}

	public void setElementsDerecha() {
		panelDerecha.setLayout(new BoxLayout(panelDerecha, BoxLayout.Y_AXIS));
		panelDerecha.setBorder(new EmptyBorder(25, 14, 14, 14));
		msgCursos.setAlignmentX(Component.CENTER_ALIGNMENT);
		selectCurso.setAlignmentX(Component.CENTER_ALIGNMENT);
		selectCurso.setMaximumSize(new Dimension(240, 34));
		
		ShowTask.add(pendiente);
		ShowTask.add(terminado);
		ShowTask.add(vencida);
		
		panelDerecha.add(msgCursos);
		panelDerecha.add(Box.createVerticalStrut(8));
		panelDerecha.add(selectCurso);
		panelDerecha.add(Box.createVerticalStrut(24));
		panelDerecha.add(pendiente);
		panelDerecha.add(Box.createVerticalStrut(10));
		panelDerecha.add(terminado);
		panelDerecha.add(Box.createVerticalStrut(10));
		panelDerecha.add(vencida);
		panelDerecha.add(Box.createVerticalGlue());
		btnCompletar.setAlignmentX(Component.CENTER_ALIGNMENT);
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



					Tarea tarea = tareasMostradas.get(pos);
					Estado estadoAnterior = tarea.getEst();

					tarea.marcarCompletada();

					try {

						gestor.guardarTarea(tarea);
						Main_Interfaz.refrescarVentanas();

					} catch (SQLException ex) {

						tarea.setEstado(estadoAnterior);
						JOptionPane.showMessageDialog(
							MenuDePendientes.this,
							"No se pudo actualizar la tarea en Supabase:\n"
							+ ex.getMessage(),
							"Error",
							JOptionPane.ERROR_MESSAGE
						);
					}
					
					
					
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
