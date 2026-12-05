package com.ibik.pbo.Pembelajaran;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class PenilaianForm extends JFrame {
    private final JTextField txtNpm = new JTextField(18);
    private final JTextField txtNama = new JTextField(18);
    private final ButtonGroup groupNilai = new ButtonGroup();
    private final DefaultTableModel model =
            new DefaultTableModel(new String[]{"NPM", "Nama", "Nilai"}, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };
    private final JTable tabel = new JTable(model);

    public PenilaianForm() {
        super("Latihan 05");
        buatMenu();

        JLabel judul = new JLabel("FORM PENILAIAN MATAKULIAH PBO", SwingConstants.CENTER);
        judul.setFont(new Font("SansSerif", Font.BOLD, 20));
        add(judul, BorderLayout.NORTH);

        JPanel nilai = new JPanel();
        for (String huruf : new String[]{"A", "B", "C", "D", "E", "F"}) {
            JRadioButton rb = new JRadioButton(huruf);
            rb.setActionCommand(huruf);
            groupNilai.add(rb);
            nilai.add(rb);
        }

        JButton btnSave = new JButton("Save");
        JButton btnDelete = new JButton("Delete");
        JButton btnClear = new JButton("Clear");
        btnSave.addActionListener(e -> simpan());
        btnDelete.addActionListener(e -> hapus());
        btnClear.addActionListener(e -> bersihkan());
        JPanel tombol = new JPanel();
        tombol.add(btnSave);
        tombol.add(btnDelete);
        tombol.add(btnClear);

        JPanel input = new JPanel(new GridLayout(0, 1, 4, 4));
        input.setBorder(BorderFactory.createTitledBorder("Data Mahasiswa"));
        input.add(new JLabel("NPM"));
        input.add(txtNpm);
        input.add(new JLabel("Nama"));
        input.add(txtNama);
        input.add(new JLabel("Nilai"));
        input.add(nilai);
        input.add(tombol);
        add(input, BorderLayout.WEST);
        add(new JScrollPane(tabel), BorderLayout.CENTER);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(750, 420);
        setLocationRelativeTo(null);
    }

    private void buatMenu() {
        JMenuItem itemNew = new JMenuItem("New");
        JMenuItem itemSave = new JMenuItem("Save");
        JMenuItem itemExit = new JMenuItem("Exit");
        itemNew.addActionListener(e -> bersihkan());
        itemSave.addActionListener(e -> simpan());
        itemExit.addActionListener(e -> System.exit(0));
        JMenu file = new JMenu("File");
        file.add(itemNew);
        file.add(itemSave);
        file.add(itemExit);

        JMenuItem itemDelete = new JMenuItem("Delete");
        itemDelete.addActionListener(e -> hapus());
        JMenu edit = new JMenu("Edit");
        edit.add(itemDelete);

        JMenuItem itemAbout = new JMenuItem("About");
        itemAbout.addActionListener(e ->
                JOptionPane.showMessageDialog(this, "Form Penilaian Matakuliah PBO"));
        JMenu help = new JMenu("Help");
        help.add(itemAbout);

        JMenuBar bar = new JMenuBar();
        bar.add(file);
        bar.add(edit);
        bar.add(help);
        setJMenuBar(bar);
    }

    private void simpan() {
        String npm = txtNpm.getText().trim();
        String nama = txtNama.getText().trim();
        if (npm.isEmpty() || nama.isEmpty() || groupNilai.getSelection() == null) {
            JOptionPane.showMessageDialog(this, "NPM, Nama, dan Nilai harus diisi");
            return;
        }
        model.addRow(new Object[]{npm, nama, groupNilai.getSelection().getActionCommand()});
        bersihkan();
    }

    private void hapus() {
        int baris = tabel.getSelectedRow();
        if (baris < 0) {
            JOptionPane.showMessageDialog(this, "Pilih data pada tabel terlebih dahulu");
            return;
        }
        model.removeRow(tabel.convertRowIndexToModel(baris));
    }

    private void bersihkan() {
        txtNpm.setText("");
        txtNama.setText("");
        groupNilai.clearSelection();
    }
}