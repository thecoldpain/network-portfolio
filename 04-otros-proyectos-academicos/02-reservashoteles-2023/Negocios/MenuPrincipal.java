package negocios;
import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import datos.*;
import presentacion.*;
public class menuPrincipal extends JFrame {

	private JPanel MenucontentPane;
	private JTextField LogintextField;
	private JTextField contraseñaTextfield;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					menuPrincipal frame = new menuPrincipal();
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
	public menuPrincipal() {
		setTitle("Men\u00FA Principal");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		MenucontentPane = new JPanel();
		MenucontentPane.setBackground(Color.CYAN);
		MenucontentPane.setBorder(UIManager.getBorder("CheckBox.border"));
		setContentPane(MenucontentPane);
		MenucontentPane.setLayout(null);
		
		JLabel Ingreso_de_usuarioslb = new JLabel("    Ingreso de usuarios");
		Ingreso_de_usuarioslb.setHorizontalAlignment(SwingConstants.CENTER);
		Ingreso_de_usuarioslb.setForeground(Color.BLUE);
		Ingreso_de_usuarioslb.setFont(new Font("Copperplate Gothic Bold", Font.ITALIC, 14));
		Ingreso_de_usuarioslb.setBounds(0, 6, 436, 70);
		MenucontentPane.add(Ingreso_de_usuarioslb);
		
		LogintextField = new JTextField();
		LogintextField.setHorizontalAlignment(SwingConstants.CENTER);
		LogintextField.setForeground(new Color(70, 130, 180));
		LogintextField.setBackground(new Color(128, 128, 128));
		LogintextField.setBounds(117, 87, 270, 20);
		MenucontentPane.add(LogintextField);
		LogintextField.setColumns(10);
		
		contraseñaTextfield = new JTextField();
		contraseñaTextfield.setHorizontalAlignment(SwingConstants.CENTER);
		contraseñaTextfield.setForeground(Color.ORANGE);
		contraseñaTextfield.setBackground(new Color(128, 128, 128));
		contraseñaTextfield.setColumns(10);
		contraseñaTextfield.setBounds(117, 153, 270, 20);
		MenucontentPane.add(contraseñaTextfield);
		
		JLabel Loginlb = new JLabel("        Login        :");
		Loginlb.setFont(new Font("Rockwell Extra Bold", Font.BOLD | Font.ITALIC, 13));
		Loginlb.setBounds(10, 88, 118, 17);
		MenucontentPane.add(Loginlb);
		
		JLabel Contraseñalb = new JLabel(" contrase\u00F1a :");
		Contraseñalb.setFont(new Font("Rockwell Extra Bold", Font.BOLD | Font.ITALIC, 13));
		Contraseñalb.setBounds(0, 154, 118, 17);
		MenucontentPane.add(Contraseñalb);
		
		JButton Aceptarbtn = new JButton("Aceptar");
		Aceptarbtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
		String Login=LogintextField.getText();
				String contraseña=contraseñaTextfield.getText();
				Menuprincipal2 v = new Menuprincipal2();
				v.setVisible(true);
				{	
				if(Login.isBlank() || contraseña.isBlank());	 			
			JOptionPane.showMessageDialog(null, "ERROR - los campos no pueden estar vacios error"); 
				}}}
				);
		Aceptarbtn.setBackground(new Color(60, 179, 113));
		Aceptarbtn.setFont(new Font("Yu Gothic Medium", Font.BOLD | Font.ITALIC, 12));
		Aceptarbtn.setForeground(new Color(0, 100, 0));
		Aceptarbtn.setBounds(39, 208, 167, 23);
		MenucontentPane.add(Aceptarbtn);
		
		
		JButton btnCancelar = new JButton("Cancelar");
		btnCancelar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				LogintextField.setText("");
				contraseñaTextfield.setText("");
			}
		});
		btnCancelar.setBackground(new Color(178, 34, 34));
		btnCancelar.setForeground(new Color(165, 42, 42));
		btnCancelar.setFont(new Font("Yu Gothic Medium", Font.BOLD | Font.ITALIC, 12));
		btnCancelar.setBounds(231, 208, 167, 23);
		MenucontentPane.add(btnCancelar);
		
	}
}
