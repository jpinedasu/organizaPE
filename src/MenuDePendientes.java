import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.*;

public class MenuDePendientes extends JFrame{
	JLabel msgpendientes = new JLabel("Pendientes");
	JComboBox<String> selectCurso = new JComboBox<> ();
	
	JLabel edII = new JLabel("ED II");
	JLabel calculo = new JLabel("CALCULO");
	JLabel dsoo = new JLabel("DSOO");
	JLabel idw  = new JLabel("IDWeb");
	JLabel linguis = new JLabel("LINGUISTICA");
	JLabel rn  = new JLabel("RN");
	JLabel tnd  = new JLabel("TND");	
	
	JLabel msgCursos = new JLabel("Cursos a elegir");
	
	JPanel panelPrinc = new JPanel(new GridLayout(1,2,5,5));
	JPanel panelDerecha = new JPanel(new FlowLayout());
	JPanel panelIzquierda = new JPanel(new BorderLayout(5,5));
	
	ButtonGroup ShowTask = new ButtonGroup();
	
	JRadioButton pendiente = new JRadioButton("Falta por Completar");
	JRadioButton terminado = new JRadioButton("Tarea Terminada :)");
	JRadioButton vencida = new JRadioButton("Vencidas");
	
	JLabel [] cursos = {
			edII, calculo, dsoo, idw, linguis, rn, tnd
	};

	private GestorTarea gestor;
	private ArrayList<Tarea> tareasMostradas = new ArrayList<>();
	DefaultListModel<String> modeloLista = new DefaultListModel<>();
	JList<String> listaTareas = new JList<>(modeloLista);
	JButton btnCompletar = new JButton("Marcar como completada");
	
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
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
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
		
		selectCurso.addItem("- - -Cursos- - -");
		for (JLabel cur : cursos) {
			
			selectCurso.addItem(cur.getText());
		}
		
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
				refrescar();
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
					refrescar();
				}
			}
		});
	}
	
	//Pide al gestor las tareas segun el estado y el curso elegidos y las muestra en la lista
	public void refrescar() {
		gestor.actualizarTareas();
		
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
			modeloLista.addElement(textoTarea(t));
		}
		msgpendientes.setText(titulo + " (" + tareasMostradas.size() + ")");
	}
	
	//Texto que se ve en la lista por cada tarea
	private String textoTarea(Tarea t) {
		Fecha_Final f = t.getFechaFinal();
		String fecha = String.format("%02d/%02d/%04d", f.getDia(), f.getMes(), f.getAno());
		//En el formulario el titulo es el curso, asi que se muestra la descripcion
		String detalle = t.getDescripcion().isEmpty() ? t.getTitulo() : t.getDescripcion();
		return "[" + t.getPrioridad() + "] " + t.getCurso().getMateria() + ": " + detalle + " - vence " + fecha;
	}
	
}
