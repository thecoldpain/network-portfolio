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
import java.awt.Color;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import java.awt.Font;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.ItemListener;
import java.awt.event.ItemEvent;
import javax.swing.ButtonGroup;
import negocios.*;
public class altausuarios extends JFrame {

	private JPanel contentPane;
	private JTextField FechaTF;
	private JTextField CorreoElectronicoTF;
	private JTextField ContraseñaTF;
	private JTextField LoginTF;
	private JTextField ApellidoTF;
	private JTextField NombreTF;
	private JTextField IdTF;
	private final ButtonGroup buttonGroup = new ButtonGroup();
	private JTextField SueldobaseTF;
	private JTextField comisionTF;

	public altausuarios() {
		setResizable(false);
		setTitle("Alta de Usuarios");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 487);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new GridLayout(0, 2, 0, 0));
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(255, 255, 0));
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel AltadeUsuarioslbl = new JLabel("Alta de Usuarios");
		AltadeUsuarioslbl.setForeground(new Color(153, 0, 153));
		AltadeUsuarioslbl.setHorizontalAlignment(SwingConstants.CENTER);
		AltadeUsuarioslbl.setBounds(0, 0, 213, 25);
		panel.add(AltadeUsuarioslbl);
		
		JLabel IDlbl = new JLabel("Id:");
		IDlbl.setHorizontalAlignment(SwingConstants.TRAILING);
		IDlbl.setFont(new Font("Arial Black", Font.PLAIN, 8));
		IDlbl.setBounds(38, 36, 47, 14);
		panel.add(IDlbl);
		
		JLabel Nombrelbl = new JLabel("Nombre:");
		Nombrelbl.setHorizontalAlignment(SwingConstants.TRAILING);
		Nombrelbl.setFont(new Font("Arial Black", Font.PLAIN, 8));
		Nombrelbl.setBounds(38, 68, 47, 14);
		panel.add(Nombrelbl);
		
		JLabel Apellidolbl = new JLabel("Apellido:");
		Apellidolbl.setHorizontalAlignment(SwingConstants.TRAILING);
		Apellidolbl.setFont(new Font("Arial Black", Font.PLAIN, 8));
		Apellidolbl.setBounds(38, 100, 47, 14);
		panel.add(Apellidolbl);
		
		JLabel Loginlbl = new JLabel("Login:");
		Loginlbl.setHorizontalAlignment(SwingConstants.TRAILING);
		Loginlbl.setFont(new Font("Arial Black", Font.PLAIN, 8));
		Loginlbl.setBounds(38, 133, 47, 14);
		panel.add(Loginlbl);
		
		JLabel Contraseñalbl = new JLabel("Contrase\u00F1a:");
		Contraseñalbl.setHorizontalAlignment(SwingConstants.TRAILING);
		Contraseñalbl.setFont(new Font("Arial Black", Font.PLAIN, 8));
		Contraseñalbl.setBounds(0, 168, 85, 14);
		panel.add(Contraseñalbl);
		
		JLabel CorreoElectronicolbl = new JLabel("Correo electronico:           ");
		CorreoElectronicolbl.setHorizontalAlignment(SwingConstants.TRAILING);
		CorreoElectronicolbl.setFont(new Font("Arial Black", Font.PLAIN, 8));
		CorreoElectronicolbl.setBounds(0, 201, 115, 14);
		panel.add(CorreoElectronicolbl);
		
		JLabel Fechalbl = new JLabel("Fecha:");
		Fechalbl.setHorizontalAlignment(SwingConstants.TRAILING);
		Fechalbl.setFont(new Font("Arial Black", Font.PLAIN, 8));
		Fechalbl.setBounds(38, 238, 47, 14);
		panel.add(Fechalbl);
		
		JRadioButton Clienterdbtn = new JRadioButton("Cliente");
		Clienterdbtn.setSelected(true);
		buttonGroup.add(Clienterdbtn);
		Clienterdbtn.addItemListener(new ItemListener() {
			public void itemStateChanged(ItemEvent e) {
			}
		});
		Clienterdbtn.setBackground(new Color(255, 255, 0));
		Clienterdbtn.setFont(new Font("Goudy Stout", Font.PLAIN, 9));
		Clienterdbtn.setHorizontalAlignment(SwingConstants.CENTER);
		Clienterdbtn.setBounds(0, 259, 104, 56);
		panel.add(Clienterdbtn);
		
		JRadioButton Empleadordbtn = new JRadioButton("Empleado");
		buttonGroup.add(Empleadordbtn);
		Empleadordbtn.addItemListener(new ItemListener() {
			public void itemStateChanged(ItemEvent e) {
			}
		});
		Empleadordbtn.setBackground(new Color(255, 255, 0));
		Empleadordbtn.setFont(new Font("Goudy Stout", Font.PLAIN, 8));
		Empleadordbtn.setHorizontalAlignment(SwingConstants.CENTER);
		Empleadordbtn.setBounds(106, 259, 107, 56);
		panel.add(Empleadordbtn);
		
		FechaTF = new JTextField();
		FechaTF.setForeground(new Color(51, 102, 204));
		FechaTF.setBounds(95, 237, 104, 14);
		panel.add(FechaTF);
		FechaTF.setColumns(10);
		
		CorreoElectronicoTF = new JTextField();
		CorreoElectronicoTF.setForeground(new Color(51, 102, 204));
		CorreoElectronicoTF.setColumns(10);
		CorreoElectronicoTF.setBounds(95, 201, 104, 14);
		panel.add(CorreoElectronicoTF);
		
		ContraseñaTF = new JTextField();
		ContraseñaTF.setForeground(new Color(51, 102, 204));
		ContraseñaTF.setColumns(10);
		ContraseñaTF.setBounds(95, 168, 104, 14);
		panel.add(ContraseñaTF);
		
		LoginTF = new JTextField();
		LoginTF.setForeground(new Color(51, 102, 204));
		LoginTF.setColumns(10);
		LoginTF.setBounds(95, 133, 104, 14);
		panel.add(LoginTF);
		
		ApellidoTF = new JTextField();
		ApellidoTF.setForeground(new Color(51, 102, 204));
		ApellidoTF.setColumns(10);
		ApellidoTF.setBounds(95, 100, 104, 14);
		panel.add(ApellidoTF);
		
		NombreTF = new JTextField();
		NombreTF.setForeground(new Color(51, 102, 204));
		NombreTF.setColumns(10);
		NombreTF.setBounds(95, 68, 104, 14);
		panel.add(NombreTF);
		
		IdTF = new JTextField();
		IdTF.setForeground(new Color(51, 102, 204));
		IdTF.setColumns(10);
		IdTF.setBounds(95, 36, 104, 14);
		panel.add(IdTF);
		

		
		JLabel SueldoBaselbl = new JLabel("Sueldo base:");
		SueldoBaselbl.setHorizontalAlignment(SwingConstants.TRAILING);
		SueldoBaselbl.setFont(new Font("Arial Black", Font.PLAIN, 8));
		SueldoBaselbl.setBounds(29, 323, 56, 14);
		panel.add(SueldoBaselbl);
		
		JLabel Comisionlbl = new JLabel("Comision:");
		Comisionlbl.setHorizontalAlignment(SwingConstants.TRAILING);
		Comisionlbl.setFont(new Font("Arial Black", Font.PLAIN, 8));
		Comisionlbl.setBounds(38, 363, 47, 13);
		panel.add(Comisionlbl);
		
		JScrollPane scrollPane = new JScrollPane();
		contentPane.add(scrollPane);
		
		JTextArea textArea = new JTextArea();
		scrollPane.setViewportView(textArea);
		
		JLabel ListadeUsuarioslbl = new JLabel("Lista de usuarios:");
		ListadeUsuarioslbl.setForeground(new Color(51, 153, 0));
		ListadeUsuarioslbl.setHorizontalAlignment(SwingConstants.CENTER);
		scrollPane.setColumnHeaderView(ListadeUsuarioslbl);
		
		SueldobaseTF = new JTextField();
		SueldobaseTF.setEnabled(false);
		SueldobaseTF.setForeground(new Color(51, 102, 204));
		SueldobaseTF.setColumns(10);
		SueldobaseTF.setBounds(95, 322, 104, 14);
		panel.add(SueldobaseTF);
		
		comisionTF = new JTextField();
		comisionTF.setEnabled(false);
		comisionTF.setForeground(new Color(51, 102, 204));
		comisionTF.setColumns(10);
		comisionTF.setBounds(95, 361, 104, 14);
		panel.add(comisionTF);
		
		JButton Aceptarbtn = new JButton("Aceptar");
		Aceptarbtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			String IDv = IdTF.getText();
			String CEv = CorreoElectronicoTF.getText();
			String Contrav = ContraseñaTF.getText();
			String Logv = LoginTF.getText();
			String Apev = ApellidoTF.getText();
			String Fechav = FechaTF.getText();
			String Nomv = NombreTF.getText();
	if (IDv.isEmpty() || CEv.isEmpty() || Contrav.isEmpty() || Logv.isEmpty() || Apev.isEmpty() || Fechav.isEmpty() || Nomv.isEmpty());
	JOptionPane.showMessageDialog(null, "Error - los campos no pueden estar vacíos");
			}
	//	else {//
		//	int idn = Integer.parseInt(IDv);//
	//		if(Empleadordbtn.isSelected()) {//
			//	empleados s = new empleados(sueldobase, comision);//
		//	}//
			});
		Aceptarbtn.setBackground(new Color(102, 204, 204));
		Aceptarbtn.setForeground(new Color(102, 153, 51));
		Aceptarbtn.setBounds(10, 398, 85, 31);
		panel.add(Aceptarbtn);
		
		JButton Cancelarbtn = new JButton("Cancelar");
		Cancelarbtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				FechaTF.setText("");
				CorreoElectronicoTF.setText("");
				ContraseñaTF.setText("");
				LoginTF.setText("");
				ApellidoTF.setText("");
				NombreTF.setText("");
				IdTF.setText("");
				SueldobaseTF.setText("");
				comisionTF.setText("");
			}
		});
		Cancelarbtn.setForeground(new Color(204, 0, 102));
		Cancelarbtn.setBackground(new Color(153, 0, 51));
		Cancelarbtn.setBounds(106, 398, 96, 31);
		panel.add(Cancelarbtn);
		
	
	}
}