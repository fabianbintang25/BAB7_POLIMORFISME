/*
 * Tugas 7 - GUI Menu Utama dengan JMenuBar
 * Desain menggunakan JMenuBar + JMenu + JMenuItem
 */
package BUS_ONLINE;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GUI_MenuUtama extends JFrame {

    private JMenuBar menuBar;
    private JMenu menuHome;
    private JMenu menuEdit;

    private JMenuItem menuItemPemesanan;
    private JMenuItem menuItemCasting;
    private JMenuItem menuItemKeluar;

    private JLabel lblMenuProgram;
    private JPanel panelKonten;

    public GUI_MenuUtama() {
        initComponents();
    }

    private void initComponents() {
        setTitle("Sistem Bus Online");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 450);
        setLocationRelativeTo(null);
        setResizable(false);

        // ── Menu Bar ──────────────────────────────────────────
        menuBar = new JMenuBar();

        // Menu Home
        menuHome = new JMenu("Home");
        menuBar.add(menuHome);

        // Menu Edit
        menuEdit = new JMenu("Edit");

        menuItemPemesanan = new JMenuItem("GUI Pemesanan Kursi");
        menuItemCasting   = new JMenuItem("GUI Demo Casting");
        menuItemKeluar    = new JMenuItem("Keluar");

        menuEdit.add(menuItemPemesanan);
        menuEdit.add(menuItemCasting);
        menuEdit.add(menuItemKeluar);

        menuBar.add(menuEdit);

        setJMenuBar(menuBar);

        // ── Panel konten ──────────────────────────────────────
        panelKonten = new JPanel(new BorderLayout());
        panelKonten.setBackground(Color.WHITE);
        panelKonten.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        lblMenuProgram = new JLabel("Menu Program", SwingConstants.CENTER);
        lblMenuProgram.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblMenuProgram.setForeground(new Color(40, 40, 40));

        panelKonten.add(lblMenuProgram, BorderLayout.CENTER);

        // ── Layout utama ──────────────────────────────────────
        JPanel panelUtama = new JPanel(new BorderLayout(10, 10));
        panelUtama.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panelUtama.setBackground(new Color(238, 238, 238));
        panelUtama.add(panelKonten, BorderLayout.CENTER);

        add(panelUtama);

        // ── Action Listeners ──────────────────────────────────
        menuItemPemesanan.addActionListener(e -> {
            lblMenuProgram.setText("GUI Pemesanan Kursi");
            GUI_PemesananKursi form = new GUI_PemesananKursi();
            form.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            form.setVisible(true);
        });

        menuItemCasting.addActionListener(e -> {
            lblMenuProgram.setText("Demo Casting");
            String hasil = DemoCasting.demonstrasiUpcasting()
                         + "\n" + DemoCasting.demonstrasiDowncasting()
                         + "\n" + DemoCasting.demonstrasiPolimorfismeArray();

            JTextArea area = new JTextArea(hasil);
            area.setFont(new Font("Consolas", Font.PLAIN, 12));
            area.setEditable(false);
            JOptionPane.showMessageDialog(this,
                new JScrollPane(area), "Hasil Demo Casting",
                JOptionPane.INFORMATION_MESSAGE);
        });

        menuItemKeluar.addActionListener(e -> {
            int ok = JOptionPane.showConfirmDialog(this,
                "Yakin ingin keluar?", "Keluar",
                JOptionPane.YES_NO_OPTION);
            if (ok == JOptionPane.YES_OPTION) System.exit(0);
        });

        menuHome.addActionListener(e -> lblMenuProgram.setText("Menu Program"));
    }

    public static void main(String[] args) {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) { /* pakai default */ }

        EventQueue.invokeLater(() -> new GUI_MenuUtama().setVisible(true));
    }
}
