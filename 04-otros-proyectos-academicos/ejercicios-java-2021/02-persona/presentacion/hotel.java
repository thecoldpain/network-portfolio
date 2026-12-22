package presentacion;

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
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JRadioButton;
import java.awt.event.ActionListener;
import java.security.Principal;
import java.awt.event.ActionEvent;
import datos.*;
;public class hotel extends JFrame {

	
	private JPanel contentPane;
	private JTextField IDTF;
	private JTextField NombreTF;
	private JTextField empleadoTF;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					hotel frame = new hotel();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public hotel() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new GridLayout(0, 2, 0, 0));
		
		JPanel panel = new JPanel();
		contentPane.add(panel);
		panel.setLayout(null);
		
		IDTF = new JTextField();
		IDTF.setBounds(86, 54, 96, 20);
		panel.add(IDTF);
		IDTF.setColumns(10);
		
		NombreTF = new JTextField();
		NombreTF.setBounds(86, 110, 96, 20);
		panel.add(NombreTF);
		NombreTF.setColumns(10);
		
		JLabel lblNewLabel_1 = new JLabel("Nuevo usuario");
		lblNewLabel_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1.setBounds(10, 11, 192, 14);
		panel.add(lblNewLabel_1);
		
		JButton aceptarbtn = new JButton("Aceptar");
		aceptarbtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			String Nomv = NombreTF.getText();
			String IDv = IDTF.getText();
		    String empv = empleadoTF.getText();
			if (Nomv.isEmpty() || IDv.isEmpty()|| empv.isEmpty()) {
			JOptionPane.showMessageDialog(null,"Error - los campos no pueden estar vacios");
			}
			else {
	int iD = Integer.parseInt(IDv);
		hotel h = new empleado(id,nombre,empleado);
	Principal.agregarHotel(h);
				
				
			
		}
			}});
		aceptarbtn.setBounds(10, 201, 89, 23);
		panel.add(aceptarbtn);
		
		JButton cancelarbtn = new JButton("Cancelar");
		cancelarbtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				NombreTF.setText("");
				IDTF.setText("");
				empleadoTF.setText("");
			}
			
		});
		cancelarbtn.setBounds(113, 201, 89, 23);
		panel.add(cancelarbtn);
		
		JLabel lblNewLabel_2 = new JLabel("         ID:");
		lblNewLabel_2.setHorizontalAlignment(SwingConstants.TRAILING);
		lblNewLabel_2.setBounds(10, 57, 48, 14);
		panel.add(lblNewLabel_2);
		
		JLabel lblNewLabel_2_1 = new JLabel("Nombre:");
		lblNewLabel_2_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_2_1.setBounds(10, 116, 66, 14);
		panel.add(lblNewLabel_2_1);
		
		empleadoTF = new JTextField();
		empleadoTF.setBounds(86, 156, 96, 20);
		panel.add(empleadoTF);
		empleadoTF.setColumns(10);
		
		JLabel lblNewLabel_3 = new JLabel("Empleado:");
		lblNewLabel_3.setBounds(10, 159, 66, 20);
		panel.add(lblNewLabel_3);
		
		JScrollPane scrollPane = new JScrollPane();
		contentPane.add(scrollPane);
		
		JTextArea textArea = new JTextArea();
		scrollPane.setViewportView(textArea);
		
		JLabel lblNewLabel = new JLabel("Lista de usuarios:");
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		scrollPane.setColumnHeaderView(lblNewLabel);
	}
}
