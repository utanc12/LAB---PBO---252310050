package com.ibik.pbo.Pembelajaran;

import java.awt.*;
import javax.swing.*;

public class RegisterForm extends JFrame {
    private final JTextField txtNama = new JTextField(18);
    private final JTextField txtEmail = new JTextField(18);
    private final JTextField txtPhone = new JTextField(18);
    private final JPasswordField txtPassword = new JPasswordField(18);
    private final JRadioButton rbFemale = new JRadioButton("Female");
    private final JRadioButton rbMale = new JRadioButton("Male");
    private final JComboBox<String> cbNegara =
            new JComboBox<>(new String[]{"Indonesia", "Malaysia", "Singapore"});

    public RegisterForm() {
        super("Register");
        ButtonGroup group = new ButtonGroup();
        group.add(rbFemale);
        group.add(rbMale);
        JPanel gender = new JPanel();
        gender.add(rbFemale);
        gender.add(rbMale);

        JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
        form.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        form.add(new JLabel("Fullname"));
        form.add(txtNama);
        form.add(new JLabel("Email"));
        form.add(txtEmail);
        form.add(new JLabel("Password"));
        form.add(txtPassword);
        form.add(new JLabel("Phone"));
        form.add(txtPhone);
        form.add(new JLabel("Gender"));
        form.add(gender);
        form.add(new JLabel("Citizenship"));
        form.add(cbNegara);
        JButton btnSubmit = new JButton("Submit");
        form.add(new JLabel("copyright IBIK @ 2022"));
        form.add(btnSubmit);
        add(form);

        btnSubmit.addActionListener(e -> submit());

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
    }

    private void submit() {
        String nama = txtNama.getText().trim();
        String email = txtEmail.getText().trim();
        String phone = txtPhone.getText().trim();
        String password = new String(txtPassword.getPassword());

        if (nama.isEmpty() || email.isEmpty() || phone.isEmpty() || password.isEmpty()
                || (!rbMale.isSelected() && !rbFemale.isSelected())) {
            JOptionPane.showMessageDialog(this, "Semua data harus diisi");
            return;
        }

        FormLogin.AKUN.put(email, password);
        String gender = rbMale.isSelected() ? "Male" : "Female";
        JOptionPane.showMessageDialog(this,
                "Data anda adalah:\nFullname: " + nama + "\nEmail: " + email
                        + "\nPhone: " + phone + "\nGender: " + gender
                        + "\nCitizenship: " + cbNegara.getSelectedItem(),
                "Berhasil ditambahkan", JOptionPane.INFORMATION_MESSAGE);
        new FormLogin().setVisible(true);
        dispose();
    }
}