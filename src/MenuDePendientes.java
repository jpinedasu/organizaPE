import java.awt.FlowLayout;
import java.awt.GridLayout;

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
	JPanel panelIzquierda = new JPanel();
	
	ButtonGroup ShowTask = new ButtonGroup();
	
	JRadioButton pendiente = new JRadioButton("Falta por Completar");
	JRadioButton terminado = new JRadioButton("Tarea Terminada :)");
	
	JLabel [] cursos = {
			edII, calculo, dsoo, idw, linguis, rn, tnd
	};
	
	public MenuDePendientes() {
		setSize(400,500);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		panelIzquierda.setLayout(new BoxLayout(panelIzquierda, BoxLayout.Y_AXIS));
		
		setElementsDerecha();
		setElementsIzquierda();
		
		panelPrinc.add(panelIzquierda);
		panelPrinc.add(panelDerecha);
		
		add(panelPrinc);
		
		setVisible(true);
	}
	
	private void setElementsIzquierda() {
		panelIzquierda.add(msgpendientes);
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
		
		panelDerecha.add(pendiente);
		panelDerecha.add(terminado);
		
	}
	
}
