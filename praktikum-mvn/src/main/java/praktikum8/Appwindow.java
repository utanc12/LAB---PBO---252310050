package praktikum8;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JButton;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Appwindow extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField UsernameField;
	private JPasswordField passwordField;
	private String username="putra";
	private String password="123";

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Appwindow frame = new Appwindow();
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
	public Appwindow() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 128, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Username");
		lblNewLabel.setBounds(29, 22, 96, 13);
		contentPane.add(lblNewLabel);
		
		UsernameField = new JTextField();
		UsernameField.setBounds(85, 19, 96, 18);
		contentPane.add(UsernameField);
		UsernameField.setColumns(10);
		
		JLabel lblNewLabel_1 = new JLabel("Password");
		lblNewLabel_1.setBounds(29, 55, 85, 12);
		contentPane.add(lblNewLabel_1);
		
		passwordField = new JPasswordField();
		passwordField.setBounds(85, 52, 96, 18);
		contentPane.add(passwordField);
		
		JButton loginbuton = new JButton("LOGIN");
		loginbuton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				handleLogin();
			}
		});
		loginbuton.setBounds(97, 95, 84, 20);
		contentPane.add(loginbuton);

	}
	
	private void handleLogin() {
	    String inputusername = UsernameField.getText();
	    String inputpassword = new String(passwordField.getPassword());

	    if (username.equals(inputusername) && password.equals(inputpassword)) {
	        JOptionPane.showMessageDialog(this, "Login berhasil!");
	        return;
	    }
	    JOptionPane.showMessageDialog(this, "Login Gagal");
	}
	
}
