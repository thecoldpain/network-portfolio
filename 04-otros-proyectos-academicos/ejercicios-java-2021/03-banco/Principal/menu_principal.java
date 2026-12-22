package Principal;
import java.awt.BorderLayout;
import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import datos.*;
import presentacion.*;

import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;


public class menu_principal extends JFrame {

	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		cuenta_nueva v = new cuenta_nueva();
		v.setVisible(true);
		
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					menu_principal frame = new menu_principal();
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
	public menu_principal() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 476, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new GridLayout(1, 0, 0, 0));
		
		JPanel panel = new JPanel();
		panel.setForeground(Color.GREEN);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JButton IngresarNuevoCliente = new JButton("Ingresar nuevo cliente");
		IngresarNuevoCliente.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			nuevo_cliente v = new nuevo_cliente();
			v.setVisible(true);{
			}
			}
			});
		IngresarNuevoCliente.setForeground(new Color(0, 128, 128));
		IngresarNuevoCliente.setBounds(69, 51, 302, 76);
		panel.add(IngresarNuevoCliente);
		
		JLabel lblNewLabel = new JLabel("menu Principal");
		lblNewLabel.setForeground(new Color(102, 0, 153));
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setBounds(69, 11, 302, 30);
		panel.add(lblNewLabel);
		
		JButton IngresarNuevaCuenta = new JButton("Ingresar cuenta nueva");
		IngresarNuevaCuenta.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cuenta_nueva v = new cuenta_nueva();
				v.setVisible(true);
			}
		});
		IngresarNuevaCuenta.setForeground(new Color(0, 128, 128));
		IngresarNuevaCuenta.setBounds(69, 154, 302, 76);
		panel.add(IngresarNuevaCuenta);
	}
}
