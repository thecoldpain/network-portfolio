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
import javax.swing.JTextField;
import java.awt.Color;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.border.LineBorder;

public class hoteles extends JFrame {

	private JPanel contentPane;
	private JTextField IDTF;
	private JTextField NombreTF;
	private JTextField DireccionTF;
	private JTextField CiudadTF;
	private JTextField PaisTF;
	private JTextField TelefonoTF;

	public hoteles() {
		setTitle("Nuevo Hotel");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 524, 392);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new GridLayout(0, 2, 0, 0));
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(107, 142, 35));
		panel.setBorder(new LineBorder(new Color(0, 0, 0)));
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel NuevoHotellbl = new JLabel("nuevo hotel");
		NuevoHotellbl.setForeground(Color.CYAN);
		NuevoHotellbl.setFont(new Font("Tahoma", Font.PLAIN, 16));
		NuevoHotellbl.setHorizontalAlignment(SwingConstants.CENTER);
		NuevoHotellbl.setBounds(0, 0, 250, 25);
		panel.add(NuevoHotellbl);
		
		JLabel IDlbl = new JLabel("ID:");
		IDlbl.setHorizontalAlignment(SwingConstants.TRAILING);
		IDlbl.setFont(new Font("Franklin Gothic Heavy", Font.PLAIN, 13));
		IDlbl.setBounds(0, 36, 75, 16);
		panel.add(IDlbl);
		
		JLabel Nombrelbl = new JLabel("nombre:");
		Nombrelbl.setHorizontalAlignment(SwingConstants.TRAILING);
		Nombrelbl.setFont(new Font("Franklin Gothic Heavy", Font.PLAIN, 13));
		Nombrelbl.setBounds(0, 78, 75, 16);
		panel.add(Nombrelbl);
		
		JLabel Direccionlbl = new JLabel("Direccion:");
		Direccionlbl.setHorizontalAlignment(SwingConstants.TRAILING);
		Direccionlbl.setFont(new Font("Franklin Gothic Heavy", Font.PLAIN, 13));
		Direccionlbl.setBounds(0, 120, 75, 16);
		panel.add(Direccionlbl);
		
		JLabel Ciudadlbl = new JLabel("ciudad:");
		Ciudadlbl.setHorizontalAlignment(SwingConstants.TRAILING);
		Ciudadlbl.setFont(new Font("Franklin Gothic Heavy", Font.PLAIN, 13));
		Ciudadlbl.setBounds(0, 164, 75, 16);
		panel.add(Ciudadlbl);
		
		JLabel Paislbl = new JLabel("pais:");
		Paislbl.setHorizontalAlignment(SwingConstants.TRAILING);
		Paislbl.setFont(new Font("Franklin Gothic Heavy", Font.PLAIN, 13));
		Paislbl.setBounds(0, 208, 75, 16);
		panel.add(Paislbl);
		
		JLabel Telefonolbl = new JLabel("telefono:");
		Telefonolbl.setHorizontalAlignment(SwingConstants.TRAILING);
		Telefonolbl.setFont(new Font("Franklin Gothic Heavy", Font.PLAIN, 13));
		Telefonolbl.setBounds(0, 252, 75, 16);
		panel.add(Telefonolbl);
		
		IDTF = new JTextField();
		IDTF.setBounds(85, 36, 155, 20);
		panel.add(IDTF);
		IDTF.setColumns(10);
		
		NombreTF = new JTextField();
		NombreTF.setColumns(10);
		NombreTF.setBounds(85, 77, 155, 20);
		panel.add(NombreTF);
		
		DireccionTF = new JTextField();
		DireccionTF.setColumns(10);
		DireccionTF.setBounds(85, 119, 155, 20);
		panel.add(DireccionTF);
		
		CiudadTF = new JTextField();
		CiudadTF.setColumns(10);
		CiudadTF.setBounds(85, 163, 155, 20);
		panel.add(CiudadTF);
		
		PaisTF = new JTextField();
		PaisTF.setColumns(10);
		PaisTF.setBounds(85, 207, 155, 20);
		panel.add(PaisTF);
		
		TelefonoTF = new JTextField();
		TelefonoTF.setColumns(10);
		TelefonoTF.setBounds(85, 251, 155, 20);
		panel.add(TelefonoTF);
		
		JButton Aceptarbtn = new JButton("Aceptar");
		Aceptarbtn.setBackground(new Color(0, 255, 0));
		Aceptarbtn.setForeground(new Color(50, 205, 50));
		Aceptarbtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			String IDv = IDTF.getText();
			String Nomv = NombreTF.getText();
			String Dirv = DireccionTF.getText();
			String Ciuv = CiudadTF.getText();
			String Paisv = PaisTF.getText();
			String Telv = TelefonoTF.getText();
			if (IDv.isEmpty() || Nomv.isEmpty() || Dirv.isEmpty() || Ciuv.isEmpty() || Paisv.isEmpty() || Telv.isEmpty());
			JOptionPane.showMessageDialog(null, "Error - los campos no pueden estar vacios");
			}
		});
		Aceptarbtn.setBounds(10, 300, 113, 23);
		panel.add(Aceptarbtn);
		
		JButton Cancelarbtn = new JButton("Cancelar");
		Cancelarbtn.setForeground(new Color(255, 0, 0));
		Cancelarbtn.setBackground(new Color(255, 0, 0));
		Cancelarbtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				IDTF.setText("");
				NombreTF.setText("");
				DireccionTF.setText("");
				CiudadTF.setText("");
				PaisTF.setText("");
				TelefonoTF.setText("");
			}
		});
		Cancelarbtn.setBounds(133, 300, 107, 23);
		panel.add(Cancelarbtn);
		
		JScrollPane scrollPane = new JScrollPane();
		contentPane.add(scrollPane);
		
		JTextArea textArea = new JTextArea();
		scrollPane.setViewportView(textArea);
		
		JLabel ListadeHoteleslbl = new JLabel("Lista de hoteles");
		ListadeHoteleslbl.setForeground(new Color(255, 0, 255));
		ListadeHoteleslbl.setHorizontalAlignment(SwingConstants.CENTER);
		scrollPane.setColumnHeaderView(ListadeHoteleslbl);
	}
}
