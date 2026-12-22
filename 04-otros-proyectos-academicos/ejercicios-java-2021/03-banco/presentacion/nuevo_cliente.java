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
import javax.swing.SwingConstants;
import java.awt.Color;
import java.awt.Font;
import javax.swing.border.LineBorder;
import javax.swing.border.SoftBevelBorder;
import javax.swing.border.BevelBorder;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class nuevo_cliente extends JFrame {

	private JPanel contentPane;
	private JTextField IDtextField;
	private JTextField nombretextField;
	private JTextField direcciontextField;
	private JTextField telefonotextField;

	/**
	 * Launch the application.
	 */

	/**
	 * Create the frame.
	 */
	public nuevo_cliente() {
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(Color.CYAN);
		contentPane.setBorder(new SoftBevelBorder(BevelBorder.LOWERED, null, null, null, null));
		setContentPane(contentPane);
		contentPane.setLayout(new GridLayout(0, 2, 0, 0));
		
		JPanel panel = new JPanel();
		panel.setBorder(new LineBorder(new Color(0, 0, 0), 2));
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel nuevoclienteLabel = new JLabel("Nuevo Cliente");
		nuevoclienteLabel.setForeground(new Color(189, 183, 107));
		nuevoclienteLabel.setHorizontalAlignment(SwingConstants.CENTER);
		nuevoclienteLabel.setBounds(0, 11, 215, 14);
		panel.add(nuevoclienteLabel);
		
		JLabel IDLabel = new JLabel("ID     :");
		IDLabel.setHorizontalAlignment(SwingConstants.TRAILING);
		IDLabel.setFont(new Font("Franklin Gothic Heavy", Font.PLAIN, 13));
		IDLabel.setBounds(38, 44, 36, 21);
		panel.add(IDLabel);
		
		IDtextField = new JTextField();
		IDtextField.setBounds(81, 48, 124, 14);
		panel.add(IDtextField);
		IDtextField.setColumns(10);
		
		JLabel nombreLabel = new JLabel("Nombre :");
		nombreLabel.setHorizontalAlignment(SwingConstants.TRAILING);
		nombreLabel.setFont(new Font("Franklin Gothic Heavy", Font.PLAIN, 13));
		nombreLabel.setBounds(12, 88, 62, 14);
		panel.add(nombreLabel);
		
		nombretextField = new JTextField();
		nombretextField.setColumns(10);
		nombretextField.setBounds(81, 88, 124, 14);
		panel.add(nombretextField);
		
		JLabel direccionLabel = new JLabel("Direccion :");
		direccionLabel.setHorizontalAlignment(SwingConstants.TRAILING);
		direccionLabel.setFont(new Font("Franklin Gothic Heavy", Font.PLAIN, 13));
		direccionLabel.setBounds(2, 127, 72, 16);
		panel.add(direccionLabel);
		
		JLabel telefonoLabel = new JLabel("Telefono :");
		telefonoLabel.setHorizontalAlignment(SwingConstants.TRAILING);
		telefonoLabel.setFont(new Font("Franklin Gothic Heavy", Font.PLAIN, 13));
		telefonoLabel.setBounds(-12, 165, 86, 14);
		panel.add(telefonoLabel);
		
		direcciontextField = new JTextField();
		direcciontextField.setColumns(10);
		direcciontextField.setBounds(81, 129, 124, 14);
		panel.add(direcciontextField);
		
		telefonotextField = new JTextField();
		telefonotextField.setColumns(10);
		telefonotextField.setBounds(81, 165, 124, 14);
		panel.add(telefonotextField);
		
		JButton AceptarButton = new JButton("Aceptar");
		AceptarButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			String idCliente = IDtextField.getText();
			String nombre=nombretextField.getText();
			String telefono=telefonotextField.getText();
			String direccion=direcciontextField.getText();
			}
		});
		AceptarButton.setBackground(new Color(102, 205, 170));
		AceptarButton.setForeground(new Color(0, 100, 0));
		AceptarButton.setBounds(12, 208, 89, 23);
		panel.add(AceptarButton);
		
		JButton CancelarButton = new JButton("Cancelar");
		CancelarButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				IDtextField.setText("");
				nombretextField.setText("");
				telefonotextField.setText("");
				direcciontextField.setText("");
			}
		});
		CancelarButton.setForeground(new Color(139, 0, 0));
		CancelarButton.setBackground(new Color(165, 42, 42));
		CancelarButton.setBounds(111, 208, 89, 23);
		panel.add(CancelarButton);
		
		JScrollPane scrollPane = new JScrollPane();
		contentPane.add(scrollPane);
		
		JTextArea textArea = new JTextArea();
		textArea.setFont(new Font("Lucida Fax", Font.PLAIN, 13));
		scrollPane.setViewportView(textArea);
		
		JLabel listadeclientesLabel = new JLabel("lista de clientes:");
		listadeclientesLabel.setBackground(Color.WHITE);
		listadeclientesLabel.setFont(new Font("Myanmar Text", Font.PLAIN, 11));
		listadeclientesLabel.setForeground(Color.BLUE);
		listadeclientesLabel.setHorizontalAlignment(SwingConstants.CENTER);
		scrollPane.setColumnHeaderView(listadeclientesLabel);
	}
}
