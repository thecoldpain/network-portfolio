package presentacion;
import datos.*;
import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.GridLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.awt.Color;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class reservas extends JFrame {

	private JPanel contentPane;
	private JTextField PrecioTF;
	private JTextField FechaFinTF;
	private JTextField FechaInicioTF;
	private JTextField NumeroTF;


	public reservas() {
		setTitle("Nueva Reserva");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 815, 385);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new GridLayout(0, 2, 0, 0));
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(127, 255, 212));
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel NuevaReservalbl = new JLabel("Nueva Reserva");
		NuevaReservalbl.setForeground(new Color(153, 51, 0));
		NuevaReservalbl.setFont(new Font("Cooper Black", Font.ITALIC, 14));
		NuevaReservalbl.setHorizontalAlignment(SwingConstants.CENTER);
		NuevaReservalbl.setBounds(0, 0, 410, 49);
		panel.add(NuevaReservalbl);
		
		JLabel Numerolbl = new JLabel("Numero:");
		Numerolbl.setHorizontalAlignment(SwingConstants.TRAILING);
		Numerolbl.setBounds(0, 60, 87, 14);
		panel.add(Numerolbl);
		
		JLabel FechaIniciolbl = new JLabel("Fecha Inicio:");
		FechaIniciolbl.setHorizontalAlignment(SwingConstants.TRAILING);
		FechaIniciolbl.setBounds(0, 115, 87, 14);
		panel.add(FechaIniciolbl);
		
		JLabel FechaFinlbl = new JLabel("Fecha Fin:");
		FechaFinlbl.setHorizontalAlignment(SwingConstants.TRAILING);
		FechaFinlbl.setBounds(0, 185, 87, 14);
		panel.add(FechaFinlbl);
		
		JLabel Preciolbl = new JLabel("Precio:");
		Preciolbl.setHorizontalAlignment(SwingConstants.TRAILING);
		Preciolbl.setBounds(0, 249, 87, 14);
		panel.add(Preciolbl);
		
		PrecioTF = new JTextField();
		PrecioTF.setBounds(125, 243, 234, 20);
		panel.add(PrecioTF);
		PrecioTF.setColumns(10);
		
		FechaFinTF = new JTextField();
		FechaFinTF.setColumns(10);
		FechaFinTF.setBounds(125, 179, 234, 20);
		panel.add(FechaFinTF);
		
		FechaInicioTF = new JTextField();
		FechaInicioTF.setColumns(10);
		FechaInicioTF.setBounds(125, 115, 234, 20);
		panel.add(FechaInicioTF);
		
		NumeroTF = new JTextField();
		NumeroTF.setColumns(10);
		NumeroTF.setBounds(125, 57, 234, 20);
		panel.add(NumeroTF);
		
		JScrollPane scrollPane = new JScrollPane();
		contentPane.add(scrollPane);
		
		JTextArea textArea = new JTextArea();
		scrollPane.setViewportView(textArea);
		
		JLabel ListadeReservaslbl = new JLabel("Lista de reservas");
		ListadeReservaslbl.setFont(new Font("Tahoma", Font.PLAIN, 16));
		ListadeReservaslbl.setHorizontalAlignment(SwingConstants.CENTER);
		scrollPane.setColumnHeaderView(ListadeReservaslbl);
		
		JButton Aceptarbtn = new JButton("Aceptar");
		Aceptarbtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			String Precv = PrecioTF.getText();
			String FechFinv = FechaFinTF.getText();
			String FechIncv = FechaInicioTF.getText();
			String Numv = NumeroTF.getText();
			if (Numv.isEmpty() || FechIncv.isEmpty() || FechFinv.isEmpty() || Precv.isEmpty());
			JOptionPane.showMessageDialog(null, "Error - los campos no pueden estar vacios");
			}
		});
		Aceptarbtn.setForeground(new Color(102, 153, 51));
		Aceptarbtn.setBackground(new Color(102, 153, 51));
		Aceptarbtn.setBounds(10, 295, 169, 23);
		panel.add(Aceptarbtn);
		
		JButton Cancelarbtn = new JButton("Cancelar");
		Cancelarbtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				PrecioTF.setText("");
				FechaFinTF.setText("");
				FechaInicioTF.setText("");
				NumeroTF.setText("");
			}
		});
		Cancelarbtn.setBackground(new Color(204, 51, 51));
		Cancelarbtn.setForeground(new Color(102, 0, 0));
		Cancelarbtn.setBounds(216, 295, 169, 23);
		panel.add(Cancelarbtn);
		
	}
}
