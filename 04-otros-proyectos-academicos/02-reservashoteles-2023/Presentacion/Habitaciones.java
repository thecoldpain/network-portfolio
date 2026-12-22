package presentacion;
import datos.*;
import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.GridLayout;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.awt.Color;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.border.LineBorder;

public class habitaciones extends JFrame {

	private JPanel contentPane;
	private JTextField NumeroTF;
	private JTextField CapacidadTF;
	private JTextField PrecioTF;

	public habitaciones() {
		setTitle("Nueva Habitacion");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 799, 431);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new GridLayout(0, 2, 0, 0));
		
		JPanel panel = new JPanel();
		panel.setBorder(new LineBorder(new Color(0, 0, 0)));
		panel.setBackground(new Color(240, 128, 128));
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel NuevaHabitacionlbl = new JLabel("Nueva habitacion");
		NuevaHabitacionlbl.setForeground(new Color(30, 144, 255));
		NuevaHabitacionlbl.setHorizontalAlignment(SwingConstants.CENTER);
		NuevaHabitacionlbl.setFont(new Font("Tahoma", Font.PLAIN, 16));
		NuevaHabitacionlbl.setBounds(0, 11, 387, 40);
		panel.add(NuevaHabitacionlbl);
		
		JLabel Numerolbl = new JLabel("Numero:");
		Numerolbl.setHorizontalAlignment(SwingConstants.TRAILING);
		Numerolbl.setFont(new Font("Tahoma", Font.PLAIN, 14));
		Numerolbl.setBounds(0, 66, 136, 21);
		panel.add(Numerolbl);
		
		JLabel Capacidadlbl = new JLabel("Capacidad:");
		Capacidadlbl.setHorizontalAlignment(SwingConstants.TRAILING);
		Capacidadlbl.setFont(new Font("Tahoma", Font.PLAIN, 14));
		Capacidadlbl.setBounds(0, 132, 136, 21);
		panel.add(Capacidadlbl);
		
		JLabel Preciolbl = new JLabel("Precio:");
		Preciolbl.setHorizontalAlignment(SwingConstants.TRAILING);
		Preciolbl.setFont(new Font("Tahoma", Font.PLAIN, 14));
		Preciolbl.setBounds(0, 199, 136, 21);
		panel.add(Preciolbl);
		
		NumeroTF = new JTextField();
		NumeroTF.setBounds(146, 68, 184, 20);
		panel.add(NumeroTF);
		NumeroTF.setColumns(10);
		
		CapacidadTF = new JTextField();
		CapacidadTF.setColumns(10);
		CapacidadTF.setBounds(146, 134, 184, 20);
		panel.add(CapacidadTF);
		
		PrecioTF = new JTextField();
		PrecioTF.setColumns(10);
		PrecioTF.setBounds(146, 201, 184, 20);
		panel.add(PrecioTF);
		
		JScrollPane scrollPane = new JScrollPane();
		contentPane.add(scrollPane);
		
		JTextArea textArea = new JTextArea();
		scrollPane.setViewportView(textArea);
		
		JLabel Listadehabitaciones = new JLabel("Lista de habitaciones");
		Listadehabitaciones.setForeground(new Color(128, 0, 128));
		Listadehabitaciones.setFont(new Font("Tahoma", Font.PLAIN, 16));
		Listadehabitaciones.setHorizontalAlignment(SwingConstants.CENTER);
		scrollPane.setColumnHeaderView(Listadehabitaciones);
		
		JButton Aceptarbtn = new JButton("Aceptar");
		Aceptarbtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			String Numv = NumeroTF.getText();
			String Capv = CapacidadTF.getText();
			String Precv = PrecioTF.getText();
			if (Numv.isEmpty() || Capv.isEmpty() || Precv.isEmpty());
			JOptionPane.showMessageDialog(null, "Error - los campos no pueden estar vacios");
			}
		});
		Aceptarbtn.setBackground(new Color(127, 255, 0));
		Aceptarbtn.setForeground(new Color(0, 128, 0));
		Aceptarbtn.setBounds(33, 301, 156, 40);
		panel.add(Aceptarbtn);
		
		JButton Cancelarbtn = new JButton("Cancelar");
		Cancelarbtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				NumeroTF.setText("");
				CapacidadTF.setText("");
				PrecioTF.setText("");
			}
		});
		Cancelarbtn.setForeground(new Color(220, 20, 60));
		Cancelarbtn.setBackground(new Color(255, 69, 0));
		Cancelarbtn.setBounds(199, 301, 156, 40);
		panel.add(Cancelarbtn);

	}

}
