package gui;

import javax.swing.*;
import java.awt.*;

public class MenuUtama extends BaseForm {

    public MenuUtama() {
        super("Peminjaman Ruang Kuliah", 500, 350);
    }

    @Override
    protected void susunKomponen() {

        JLabel judul = new JLabel(
                "SISTEM PEMINJAMAN RUANG KULIAH",
                JLabel.CENTER
        );

        judul.setFont(new Font("Arial", Font.BOLD, 18));

        // Tombol masing-masing modul
        JButton btnPemakaian = new JButton("Data Pemakaian");
        JButton btnDosen = new JButton("Data Dosen");
        JButton btnRuang = new JButton("Data Ruang");
        JButton btnGedung = new JButton("Data Gedung");
        JButton btnKeluar = new JButton("Keluar");

        // Aksi tombol Pemakaian
        btnPemakaian.addActionListener(e ->
                new FormPemakaian().setVisible(true)
        );

        // Aksi tombol Dosen
        btnDosen.addActionListener(e ->
                new FormDosen().setVisible(true)
        );

        // Aksi tombol Ruang
        btnRuang.addActionListener(e ->
                new FormRuang().setVisible(true)
        );

        // Aksi tombol Gedung
        btnGedung.addActionListener(e ->
                new FormGedung().setVisible(true)
        );

        // Aksi tombol Keluar
        btnKeluar.addActionListener(e -> dispose());

        // Panel tombol
        JPanel panelTombol = new JPanel(new GridLayout(2, 2, 10, 10));

        panelTombol.setBorder(
                BorderFactory.createEmptyBorder(20, 30, 20, 30)
        );

        panelTombol.add(btnPemakaian);
        panelTombol.add(btnDosen);
        panelTombol.add(btnRuang);
        panelTombol.add(btnGedung);

        // Panel bawah
        JPanel panelBawah = new JPanel();
        panelBawah.add(btnKeluar);

        // Mengatur tampilan utama
        setLayout(new BorderLayout());

        add(judul, BorderLayout.NORTH);
        add(panelTombol, BorderLayout.CENTER);
        add(panelBawah, BorderLayout.SOUTH);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
                new MenuUtama().setVisible(true)
        );
    }
}