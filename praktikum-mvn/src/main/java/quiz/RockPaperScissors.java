package quiz;

import java.awt.EventQueue;
import java.util.Random;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

public class RockPaperScissors extends JFrame {

    private final String[] pilihan = {"batu", "gunting", "kertas"};
    private final Random random = new Random();

    private int skorPlayer = 0;
    private int skorComputer = 0;

    private JLabel lblSkorPlayer;
    private JLabel lblSkorComputer;
    private JLabel lblPilihanPlayer;
    private JLabel lblPilihanComputer;

    public RockPaperScissors() {
        setTitle("Rock Paper Scissors");
        setSize(500, 340);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setLayout(null);

        JLabel lblSkor = new JLabel("SKOR", SwingConstants.CENTER);
        lblSkor.setBounds(210, 15, 60, 25);
        getContentPane().add(lblSkor);

        JLabel lblStrip = new JLabel("-", SwingConstants.CENTER);
        lblStrip.setBounds(210, 40, 60, 25);
        getContentPane().add(lblStrip);

        JLabel lblPlayer = new JLabel("PLAYER", SwingConstants.CENTER);
        lblPlayer.setBounds(25, 65, 110, 25);
        getContentPane().add(lblPlayer);

        JLabel lblComputer = new JLabel("COMPUTER", SwingConstants.CENTER);
        lblComputer.setBounds(365, 65, 100, 25);
        getContentPane().add(lblComputer);

        lblSkorPlayer = new JLabel("0", SwingConstants.CENTER);
        lblSkorPlayer.setBounds(150, 40, 60, 25);
        getContentPane().add(lblSkorPlayer);

        lblSkorComputer = new JLabel("0", SwingConstants.CENTER);
        lblSkorComputer.setBounds(270, 40, 60, 25);
        getContentPane().add(lblSkorComputer);

        lblPilihanPlayer = new JLabel("", SwingConstants.CENTER);
        lblPilihanPlayer.setBounds(150, 160, 100, 25);
        getContentPane().add(lblPilihanPlayer);

        lblPilihanComputer = new JLabel("", SwingConstants.CENTER);
        lblPilihanComputer.setBounds(310, 160, 100, 25);
        getContentPane().add(lblPilihanComputer);

        JButton btnBatu = new JButton("BATU");
        btnBatu.setBounds(30, 100, 100, 25);
        btnBatu.addActionListener(e -> mainkan("batu"));
        getContentPane().add(btnBatu);

        JButton btnGunting = new JButton("GUNTING");
        btnGunting.setBounds(30, 160, 100, 25);
        btnGunting.addActionListener(e -> mainkan("gunting"));
        getContentPane().add(btnGunting);

        JButton btnKertas = new JButton("KERTAS");
        btnKertas.setBounds(30, 220, 100, 25);
        btnKertas.addActionListener(e -> mainkan("kertas"));
        getContentPane().add(btnKertas);
    }

    private void mainkan(String player) {
        String computer = pilihan[random.nextInt(pilihan.length)];
        lblPilihanPlayer.setText(player);
        lblPilihanComputer.setText(computer);

        if (player.equals(computer)) {
            return;
        }

        boolean playerMenang =
                (player.equals("batu") && computer.equals("gunting"))
             || (player.equals("gunting") && computer.equals("kertas"))
             || (player.equals("kertas") && computer.equals("batu"));

        if (playerMenang) {
            skorPlayer++;
        } else {
            skorComputer++;
        }

        lblSkorPlayer.setText(String.valueOf(skorPlayer));
        lblSkorComputer.setText(String.valueOf(skorComputer));
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> new RockPaperScissors().setVisible(true));
    }
}