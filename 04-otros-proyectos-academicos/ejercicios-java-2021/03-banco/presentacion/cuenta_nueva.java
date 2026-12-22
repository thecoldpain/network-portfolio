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
import javax.swing.border.LineBorder;
import javax.swing.border.BevelBorder;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class cuenta_nueva extends JFrame {

	private JPanel contentPane;
	private JTextField IDtextField;
	private JTextField ClientetextField;
	private JTextField TipotextField;
	private JTextField MonedatextField;
	private JTextField SaldotextField;

	/**
	 * Launch the application.
	 */
	

	/**
	 * Create the frame.
	 */
	public cuenta_nueva() {
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 432, 308);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(0, 128, 0));
		contentPane.setBorder(new BevelBorder(BevelBorder.LOWERED, null, null, null, null));
		setContentPane(contentPane);
		contentPane.setLayout(new GridLayout(0, 2, 0, 0));
		
		JPanel panel = new JPanel();
		panel.setBorder(new LineBorder(new Color(0, 0, 0), 2));
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel NuevacuentaLabel = new JLabel("Nueva cuenta");
		NuevacuentaLabel.setForeground(new Color(128, 0, 128));
		NuevacuentaLabel.setHorizontalAlignment(SwingConstants.CENTER);
		NuevacuentaLabel.setBounds(10, 11, 187, 14);
		panel.add(NuevacuentaLabel);
		
		JLabel IDLabel = new JLabel("ID    :");
		IDLabel.setFont(new Font("Franklin Gothic Heavy", Font.PLAIN, 13));
		IDLabel.setHorizontalAlignment(SwingConstants.TRAILING);
		IDLabel.setBounds(22, 49, 47, 14);
		panel.add(IDLabel);
		
		JLabel ClienteLabel = new JLabel("Cliente :");
		ClienteLabel.setHorizontalAlignment(SwingConstants.TRAILING);
		ClienteLabel.setFont(new Font("Franklin Gothic Heavy", Font.PLAIN, 13));
		ClienteLabel.setBounds(10, 85, 59, 14);
		panel.add(ClienteLabel);
		
		JLabel TipoLabel = new JLabel("Tipo   :");
		TipoLabel.setHorizontalAlignment(SwingConstants.TRAILING);
		TipoLabel.setFont(new Font("Franklin Gothic Heavy", Font.PLAIN, 13));
		TipoLabel.setBounds(10, 121, 59, 14);
		panel.add(TipoLabel);
		
		JLabel MonedaLabel = new JLabel("Moneda :");
		MonedaLabel.setHorizontalAlignment(SwingConstants.TRAILING);
		MonedaLabel.setFont(new Font("Franklin Gothic Heavy", Font.PLAIN, 13));
		MonedaLabel.setBounds(10, 157, 59, 14);
		panel.add(MonedaLabel);
		
		JLabel SaldoLabel = new JLabel("Saldo  :");
		SaldoLabel.setHorizontalAlignment(SwingConstants.TRAILING);
		SaldoLabel.setFont(new Font("Franklin Gothic Heavy", Font.PLAIN, 13));
		SaldoLabel.setBounds(10, 193, 59, 14);
		panel.add(SaldoLabel);
		
		IDtextField = new JTextField();
		IDtextField.setBounds(90, 49, 96, 14);
		panel.add(IDtextField);
		IDtextField.setColumns(10);
		
		ClientetextField = new JTextField();
		ClientetextField.setColumns(10);
		ClientetextField.setBounds(90, 83, 96, 14);
		panel.add(ClientetextField);
		
		TipotextField = new JTextField();
		TipotextField.setColumns(10);
		TipotextField.setBounds(90, 119, 96, 14);
		panel.add(TipotextField);
		
		MonedatextField = new JTextField();
		MonedatextField.setColumns(10);
		MonedatextField.setBounds(90, 157, 96, 14);
		panel.add(MonedatextField);
		
		SaldotextField = new JTextField();
		SaldotextField.setColumns(10);
		SaldotextField.setBounds(90, 191, 96, 14);
		panel.add(SaldotextField);
		
		JButton AceptarButton = new JButton("Aceptar");
		AceptarButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			String idCuentaB = IDtextField.getText();
			String titularB = ClientetextField.getText();
			String tipoB = TipotextField.getText();
			String monedaB = MonedatextField.getText();
			String saldoB = SaldotextField.getText();
			
			if(idCuentaB.isEmpty()|| titularB.isEmpty() || tipoB.isEmpty() || monedaB.isEmpty() || saldoB.isEmpty()) {
			}});
		AceptarButton.setBackground(new Color(127, 255, 212));
		AceptarButton.setForeground(new Color(0, 128, 0));
		AceptarButton.setBounds(10, 233, 89, 23);
		panel.add(AceptarButton);
		
		
		JButton CancelarButton = new JButton("Cancelar");
		CancelarButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				IDtextField.setText("");
				ClientetextField.setText("");
				TipotextField.setText("");
				MonedatextField.setText("");
				SaldotextField.setText("");
			}
		});
		CancelarButton.setBackground(new Color(178, 34, 34));
		CancelarButton.setForeground(new Color(139, 0, 0));
		CancelarButton.setBounds(108, 233, 89, 23);
		panel.add(CancelarButton);
		
		JScrollPane scrollPane = new JScrollPane();
		contentPane.add(scrollPane);
		
		JTextArea textArea = new JTextArea();
		scrollPane.setViewportView(textArea);
		
		JLabel ListadecuentasLabel = new JLabel("lista de cuentas:");
		ListadecuentasLabel.setFont(new Font("Segoe UI Historic", Font.PLAIN, 11));
		ListadecuentasLabel.setForeground(new Color(72, 209, 204));
		ListadecuentasLabel.setHorizontalAlignment(SwingConstants.CENTER);
		scrollPane.setColumnHeaderView(ListadecuentasLabel);
	}
}
