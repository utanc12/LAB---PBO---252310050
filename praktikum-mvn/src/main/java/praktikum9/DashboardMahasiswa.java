package praktikum9;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import java.awt.BorderLayout;
import java.awt.Dimension;

import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;

public class DashboardMahasiswa extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;
	private JTable table;
	private DefaultTableModel model;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					DashboardMahasiswa frame = new DashboardMahasiswa();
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
	public DashboardMahasiswa() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		
		JPanel panel = new JPanel();
		contentPane.add(panel, BorderLayout.WEST);
		panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
		
		JLabel lblNama = new JLabel("Nama");
		panel.add(lblNama);
		
		textField = new JTextField();
		textField.setMaximumSize(new Dimension(240,20));
		panel.add(textField);
		textField.setColumns(10);
		
		JLabel lblNewLabel = new JLabel("NPM");
		panel.add(lblNewLabel);
		
		textField_1 = new JTextField();
		textField_1.setMaximumSize(new Dimension(240, 20));
		textField_1.setColumns(10);
		panel.add(textField_1);
		
		JLabel lblKelas = new JLabel("Kelas");
		panel.add(lblKelas);
		
		textField_2 = new JTextField();
		textField_2.setMaximumSize(new Dimension(240, 20));
		textField_2.setColumns(10);
		panel.add(textField_2);
		
		JButton btnNewButton = new JButton("ADD");
		panel.add(btnNewButton);
		
		JButton btnDelete = new JButton("Delete");
		panel.add(btnDelete);
		
		JButton btnNewButton_1_1 = new JButton("Reset");
		panel.add(btnNewButton_1_1);
		
		JScrollPane scrollPane = new JScrollPane();
		contentPane.add(scrollPane, BorderLayout.CENTER);
		
		String[] header= {
				"Nama",
				"NPM",
				"Kelas"
		};
		
		model = new DefaultTableModel(header,0);
		table = new JTable();
		scrollPane.setViewportView(table);

	}

}
