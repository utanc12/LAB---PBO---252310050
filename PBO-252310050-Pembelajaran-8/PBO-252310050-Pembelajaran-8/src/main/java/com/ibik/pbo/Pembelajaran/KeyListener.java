package com.ibik.pbo.Pembelajaran;

import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.*;

public class KeyListener extends JPanel {
    private static final int LEBAR = 80;
    private static final int TINGGI = 50;
    private static final int LANGKAH = 10;

    private int x = 160;
    private int y = 60;
    private boolean ikanKedua = false;
    private boolean hadapKiri = false;

    public KeyListener() {
        setBackground(Color.BLUE);
        setPreferredSize(new Dimension(400, 180));
        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                gerak(e.getKeyCode());
            }
        });
    }

    private void gerak(int tombol) {
        int dx = 0;
        int dy = 0;
        switch (tombol) {
            case KeyEvent.VK_A, KeyEvent.VK_LEFT -> {
                dx = -LANGKAH;
                hadapKiri = true;
            }
            case KeyEvent.VK_D, KeyEvent.VK_RIGHT -> {
                dx = LANGKAH;
                hadapKiri = false;
            }
            case KeyEvent.VK_W, KeyEvent.VK_UP -> dy = -LANGKAH;
            case KeyEvent.VK_S, KeyEvent.VK_DOWN -> dy = LANGKAH;
            default -> {
                return;
            }
        }

        int maxX = getWidth() - LEBAR;
        int maxY = getHeight() - TINGGI;
        int baruX = Math.max(0, Math.min(x + dx, maxX));
        int baruY = Math.max(0, Math.min(y + dy, maxY));

        boolean kenaTepiX = baruX != x && (baruX == 0 || baruX == maxX);
        boolean kenaTepiY = baruY != y && (baruY == 0 || baruY == maxY);
        if (kenaTepiX || kenaTepiY) {
            ikanKedua = !ikanKedua;
        }

        x = baruX;
        y = baruY;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.translate(x, y);
        if (hadapKiri) {    
            g2.translate(LEBAR, 0);
            g2.scale(-1, 1);
        }
        // ekor
        g2.setColor(ikanKedua ? Color.YELLOW : Color.RED);
        g2.fillPolygon(new int[]{0, 25, 0}, new int[]{5, 25, 45}, 3);
        // badan
        g2.setColor(ikanKedua ? Color.ORANGE : Color.WHITE);
        g2.fillOval(18, 5, 62, 40);
        // mata
        g2.setColor(Color.BLACK);
        g2.fillOval(60, 17, 8, 8);
        g2.dispose();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Contoh Key Listener");
            KeyListener panel = new KeyListener();
            frame.add(panel);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
            panel.requestFocusInWindow();
        });
    }
}