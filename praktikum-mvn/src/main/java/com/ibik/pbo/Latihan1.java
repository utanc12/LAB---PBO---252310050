package com.ibik.pbo;

import java.awt.EventQueue;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.UIManager;

public class Latihan1 extends JFrame {

    private static final String HALO = "ハロー"; 
    private static final String SEMUA = "ทุกคน";   

    public Latihan1() {
        setTitle("Latihan 01");
        setSize(320, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setLayout(null);

        Font font = new Font(Font.DIALOG, Font.PLAIN, 12);

        JButton btnHalo = new JButton(HALO);
        btnHalo.setFont(font);
        btnHalo.setBounds(60, 20, 85, 25);
        btnHalo.addActionListener(e -> tampilkan(HALO, HALO + " is a word for 'Hello'"));
        getContentPane().add(btnHalo);

        JButton btnSemua = new JButton(SEMUA);
        btnSemua.setFont(font);
        btnSemua.setBounds(160, 20, 85, 25);
        btnSemua.addActionListener(e -> tampilkan(SEMUA, SEMUA + " is a word for 'Everyone'"));
        getContentPane().add(btnSemua);

        JButton btnIbik = new JButton("IBIK");
        btnIbik.setFont(font);
        btnIbik.setBounds(110, 65, 85, 25);
        btnIbik.addActionListener(e -> tampilkan("IBIK",
                "IBIK is an acronym for 'Institute Bisnis dan Informatika Kesatuan'"));
        getContentPane().add(btnIbik);
    }

    private void tampilkan(String tombol, String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "You just click " + tombol,
                JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        UIManager.put("OptionPane.messageFont", new Font(Font.DIALOG, Font.PLAIN, 12));
        EventQueue.invokeLater(() -> new Latihan1().setVisible(true));
    }
}