package negocios;
import datos.*;
import presentacion.*;
import presentacion.habitaciones;
import presentacion.hoteles;
import presentacion.reservas;
import presentacion.usuarios;

import java.awt.Color;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.MatteBorder;

public class Menuprincipal2 extends JFrame {

	
	/**
	 * 
	 */

	private JPanel contentPane;

	/**

			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Menuprincipal2() {
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setTitle("Menu Principal");
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(Color.CYAN);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel opcioneslb = new JLabel("opciones:");
		opcioneslb.setHorizontalAlignment(SwingConstants.CENTER);
		opcioneslb.setForeground(new Color(0, 0, 255));
		opcioneslb.setBackground(new Color(255, 0, 0));
		opcioneslb.setBounds(0, 11, 436, 31);
		contentPane.add(opcioneslb);
		
		JPanel panel = new JPanel();
		panel.setForeground(new Color(0, 255, 0));
		panel.setBackground(new Color(0, 255, 0));
		panel.setBorder(new MatteBorder(1, 1, 1, 1, (Color) new Color(0, 0, 0)));
		panel.setBounds(45, 53, 337, 130);
		contentPane.add(panel);
		panel.setLayout(new GridLayout(2, 2, 0, 0));
		
		JButton Usuariobtn = new JButton("Usuarios");
		Usuariobtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				usuarios v = new usuarios();
				v.setVisible(true);
			}
		});
		Usuariobtn.setIcon(null);
		Usuariobtn.setForeground(new Color(189, 183, 107));
		panel.add(Usuariobtn);
		
		JButton Hotelesbtn = new JButton("Hoteles");
		Hotelesbtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				hoteles v = new hoteles();
				v.setVisible(true);
			}
		});
		Hotelesbtn.setForeground(new Color(102, 205, 170));
		panel.add(Hotelesbtn);
		
		JButton Habitacionesbtn = new JButton("Habitaciones");
		Habitacionesbtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				habitaciones v = new habitaciones();
				v.setVisible(true);
			}
		});
		Habitacionesbtn.setForeground(new Color(199, 21, 133));
		panel.add(Habitacionesbtn);
		
		JButton Reservasbtn = new JButton("Reservas");
		Reservasbtn.setForeground(Color.BLUE);
		Reservasbtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				reservas v = new reservas();
				v.setVisible(true);
			}
		});
		panel.add(Reservasbtn);
		
		JButton Salirbtn = new JButton("Salir");
		Salirbtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				menuPrincipal v = new menuPrincipal();
				v.setVisible(true);
				}
		});
		Salirbtn.setBackground(new Color(220, 20, 60));
		Salirbtn.setForeground(new Color(220, 20, 60));
		Salirbtn.setBounds(138, 229, 159, 23);
		contentPane.add(Salirbtn);
	} 
}
	/**
	
			}
		});
	}
	
	/**
	 * Create the frame.
	 */
	