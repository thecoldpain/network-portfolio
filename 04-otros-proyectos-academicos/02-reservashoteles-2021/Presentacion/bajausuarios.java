package presentacion;
import datos.*;
import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.GridLayout;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class bajausuarios extends JFrame {

	private JPanel contentPane;
	private JTextField IDTF;
	private JTextField LoginTF;
	private JTextField EmailTF;
	private JTextField ApellidoTF;

	public bajausuarios() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new GridLayout(1, 0, 0, 0));
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(204, 153, 51));
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel EliminarUsuariolbl = new JLabel("Eliminar Usuario");
		EliminarUsuariolbl.setForeground(new Color(51, 204, 204));
		EliminarUsuariolbl.setFont(new Font("Algerian", Font.PLAIN, 14));
		EliminarUsuariolbl.setHorizontalAlignment(SwingConstants.CENTER);
		EliminarUsuariolbl.setBounds(0, 0, 426, 43);
		panel.add(EliminarUsuariolbl);
		
		JLabel IDlbl = new JLabel("ID:");
		IDlbl.setFont(new Font("Rockwell Extra Bold", Font.PLAIN, 11));
		IDlbl.setHorizontalAlignment(SwingConstants.TRAILING);
		IDlbl.setBounds(20, 46, 47, 14);
		panel.add(IDlbl);
		
		JLabel Loginlbl = new JLabel("Login:");
		Loginlbl.setHorizontalAlignment(SwingConstants.TRAILING);
		Loginlbl.setFont(new Font("Rockwell Extra Bold", Font.PLAIN, 11));
		Loginlbl.setBounds(20, 83, 47, 14);
		panel.add(Loginlbl);
		
		JLabel Emaillbl = new JLabel("E-mail:");
		Emaillbl.setHorizontalAlignment(SwingConstants.TRAILING);
		Emaillbl.setFont(new Font("Rockwell Extra Bold", Font.PLAIN, 11));
		Emaillbl.setBounds(10, 123, 57, 14);
		panel.add(Emaillbl);
		
		JLabel Apellidolbl = new JLabel("Apellido:");
		Apellidolbl.setHorizontalAlignment(SwingConstants.TRAILING);
		Apellidolbl.setFont(new Font("Rockwell Extra Bold", Font.PLAIN, 11));
		Apellidolbl.setBounds(0, 162, 67, 14);
		panel.add(Apellidolbl);
		
		IDTF = new JTextField();
		IDTF.setBounds(123, 43, 186, 20);
		panel.add(IDTF);
		IDTF.setColumns(10);
		
		LoginTF = new JTextField();
		LoginTF.setColumns(10);
		LoginTF.setBounds(123, 80, 186, 20);
		panel.add(LoginTF);
		
		EmailTF = new JTextField();
		EmailTF.setColumns(10);
		EmailTF.setBounds(123, 120, 186, 20);
		panel.add(EmailTF);
		
		ApellidoTF = new JTextField();
		ApellidoTF.setColumns(10);
		ApellidoTF.setBounds(123, 159, 186, 20);
		panel.add(ApellidoTF);
		
		JButton Aceptarbtn = new JButton("Aceptar");
		Aceptarbtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			
			}
		});
		Aceptarbtn.setBackground(new Color(102, 204, 153));
		Aceptarbtn.setForeground(new Color(102, 153, 51));
		Aceptarbtn.setBounds(69, 208, 89, 23);
		panel.add(Aceptarbtn);
		
		JButton Cancelarbtn = new JButton("Cancelar");
		Cancelarbtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				IDTF.setText("");
				LoginTF.setText("");
				EmailTF.setText("");
				ApellidoTF.setText("");
			}
		});
		Cancelarbtn.setForeground(new Color(153, 0, 51));
		Cancelarbtn.setBackground(new Color(204, 102, 102));
		Cancelarbtn.setBounds(275, 208, 89, 23);
		panel.add(Cancelarbtn);
		
		JButton Buscarbtn = new JButton("Buscar");
		Buscarbtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		Buscarbtn.setFont(new Font("Franklin Gothic Heavy", Font.PLAIN, 11));
		Buscarbtn.setBackground(new Color(0, 102, 153));
		Buscarbtn.setForeground(new Color(51, 51, 204));
		Buscarbtn.setBounds(173, 187, 89, 20);
		panel.add(Buscarbtn);
	}

}
