package com.ibik.pbo.Pembelajaran;

import java.awt.*;
import java.util.HashMap;
import java.util.Map;
import javax.swing.*;

public class FormLogin extends JFrame {
   
	
    static final Map<String, String> AKUN = new HashMap<>();
    static {
        AKUN.put("asdos.pbo@ibik.ac.id", "123456");
    }

    private final JTextField txtEmail = new JTextField(18);
    private final JPasswordField txtPassword = new JPasswordField(18);

    public FormLogin() {
        super("Login");
        JPanel form = new JPanel(new GridLayout(0, 1, 4, 4));
        form.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        form.add(new JLabel("Email"));
        form.add(txtEmail);
        form.add(new JLabel("Password"));
        form.add(txtPassword);
        form.add(new JCheckBox("Remember password ?"));

        JButton btnRegister = new JButton("Register");
        JButton btnLogin = new JButton("Login");
        JPanel tombol = new JPanel();
        tombol.add(btnRegister);
        tombol.add(btnLogin);
        form.add(tombol);
        form.add(new JLabel("copyright IBIK @ 2022", SwingConstants.CENTER));
        add(form);

        btnRegister.addActionListener(e -> {
            new RegisterForm().setVisible(true);
            dispose();
        });
        btnLogin.addActionListener(e -> login());

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
    }

    private void login() {
        String email = txtEmail.getText().trim();
        String password = new String(txtPassword.getPassword());

        if (password.equals(AKUN.get(email))) {
            JOptionPane.showMessageDialog(this, "Selamat datang Asisten Dosen PBO",
                    "Data ditemukan", JOptionPane.INFORMATION_MESSAGE);
            new PenilaianForm().setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Email atau password salah",
                    "Data tidak ditemukan", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FormLogin().setVisible(true));
    }
}
