package presentacion;
import datos.*;
import negocios.menuPrincipal;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.GridLayout;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Color;
import java.awt.Font;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class usuarios extends JFrame {

	private JPanel contentPane;

	public usuarios() {
		setTitle("Usuarios");
		setResizable(false);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new GridLayout(1, 0, 0, 0));
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(188, 143, 143));
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel Usuarioslbl = new JLabel("Usuarios");
		Usuarioslbl.setFont(new Font("Broadway", Font.ITALIC, 20));
		Usuarioslbl.setForeground(new Color(51, 102, 102));
		Usuarioslbl.setHorizontalAlignment(SwingConstants.CENTER);
		Usuarioslbl.setBounds(0, 0, 426, 60);
		panel.add(Usuarioslbl);
		
		JButton Altadeusuariobtn = new JButton("Alta de usuario");
		Altadeusuariobtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				altausuarios v = new altausuarios();
				v.setVisible(true);}
		});
		Altadeusuariobtn.setBackground(new Color(102, 153, 51));
		Altadeusuariobtn.setForeground(new Color(51, 204, 153));
		Altadeusuariobtn.setBounds(52, 74, 130, 76);
		panel.add(Altadeusuariobtn);
		
		JButton BajaDeUsuariobtn = new JButton("Baja de usuario");
		BajaDeUsuariobtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				bajausuarios v = new bajausuarios();
				v.setVisible(true);
			}
		});
		BajaDeUsuariobtn.setForeground(new Color(139, 0, 139));
		BajaDeUsuariobtn.setBackground(new Color(204, 0, 204));
		BajaDeUsuariobtn.setBounds(241, 74, 130, 76);
		panel.add(BajaDeUsuariobtn);
	}

}
