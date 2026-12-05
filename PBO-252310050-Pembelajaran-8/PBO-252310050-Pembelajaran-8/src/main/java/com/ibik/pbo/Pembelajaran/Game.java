package com.ibik.pbo.Pembelajaran;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;

public class Game extends JFrame {
    private final JButton[] kotak = new JButton[9];
    private final JLabel lblSkor = new JLabel("Score X:0  O:0", SwingConstants.CENTER);
    private String giliran = "X";
    private int skorX = 0;
    private int skorO = 0;

    public Game() {
        super("Tic Tac Toe");
        add(lblSkor, BorderLayout.NORTH);

        JPanel papan = new JPanel(new GridLayout(3, 3, 4, 4));
        for (int i = 0; i < 9; i++) {
            JButton tombol = new JButton("");
            tombol.setFont(new Font("SansSerif", Font.BOLD, 28));
            tombol.addMouseListener(new MouseAdapter() {
                @Override
                public void mousePressed(MouseEvent e) {
                    if (SwingUtilities.isLeftMouseButton(e)) {
                        isiKotak(tombol);
                    }
                }
            });
            kotak[i] = tombol;
            papan.add(tombol);
        }
        add(papan, BorderLayout.CENTER);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(300, 320);
        setLocationRelativeTo(null);
    }

    private void isiKotak(JButton tombol) {
        if (!tombol.getText().isEmpty()) {
            return;
        }
        tombol.setText(giliran);

        if (menang()) {
            if (giliran.equals("X")) {
                skorX++;
            } else {
                skorO++;
            }
            lblSkor.setText("Score X:" + skorX + "  O:" + skorO);
            JOptionPane.showMessageDialog(this, giliran + " got point 1");
            reset();
        } else if (penuh()) {
            JOptionPane.showMessageDialog(this, "Seri!");
            reset();
        } else {
            giliran = giliran.equals("X") ? "O" : "X";
        }
    }

    private boolean menang() {
        int[][] pola = {{0, 1, 2}, {3, 4, 5}, {6, 7, 8}, {0, 3, 6},
                        {1, 4, 7}, {2, 5, 8}, {0, 4, 8}, {2, 4, 6}};
        for (int[] p : pola) {
            if (kotak[p[0]].getText().equals(giliran)
                    && kotak[p[1]].getText().equals(giliran)
                    && kotak[p[2]].getText().equals(giliran)) {
                return true;
            }
        }
        return false;
    }

    private boolean penuh() {
        for (JButton b : kotak) {
            if (b.getText().isEmpty()) {
                return false;
            }
        }
        return true;
    }

    private void reset() {
        for (JButton b : kotak) {
            b.setText("");
        }
        giliran = "X";
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Game().setVisible(true));
    }
}