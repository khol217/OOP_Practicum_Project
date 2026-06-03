package helper;

import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.awt.event.ActionEvent;

public class UIHelper {

    // KELOMPOK WARNA ACCENT (TEAL / EMERALD)
    public static final Color COLOR_PRIMARY = new Color(0x0D, 0x94, 0x88);      // Teal 600
    public static final Color COLOR_PRIMARY_DARK = new Color(0x0F, 0x76, 0x6E); // Teal 700
    public static final Color COLOR_PRIMARY_LIGHT = new Color(0xCC, 0xFB, 0xF1);// Teal 100
    public static final Color COLOR_TEXT_DARK = new Color(0x1E, 0x29, 0x3B);    // Slate 800
    public static final Color COLOR_TEXT_MUTED = new Color(0x64, 0x74, 0x8B);   // Slate 500
    public static final Color COLOR_BG_LIGHT = new Color(0xF8, 0xFA, 0xFC);     // Slate 50
    public static final Color COLOR_BORDER = new Color(0xE2, 0xE8, 0xF0);       // Slate 200

    // FONT STANDAR MODERN
    public static final Font FONT_TITLE = new Font("Segoe UI", Font.BOLD, 18);
    public static final Font FONT_SUBTITLE = new Font("Segoe UI", Font.PLAIN, 12);
    public static final Font FONT_LABEL = new Font("Segoe UI", Font.BOLD, 12);
    public static final Font FONT_FIELD = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font FONT_BUTTON = new Font("Segoe UI", Font.BOLD, 13);

    /**
     * Mengatur Look and Feel FlatLaf Light dan kustomisasi global Swing.
     */
    public static void setupLookAndFeel() {
        try {
            // Aktifkan Anti-Aliasing font untuk teks yang halus
            System.setProperty("awt.useSystemAAFontSettings", "on");
            System.setProperty("swing.aatext", "true");

            // Setup tema terang FlatLaf
            FlatLightLaf.setup();

            // Setel properti sudut membulat global
            UIManager.put("Button.arc", 8);
            UIManager.put("Component.arc", 8);
            UIManager.put("TextComponent.arc", 8);
            UIManager.put("ScrollBar.arc", 8);

            // Setel properti JTable global
            UIManager.put("Table.rowHeight", 32);
            UIManager.put("Table.showHorizontalLines", true);
            UIManager.put("Table.showVerticalLines", false);
            UIManager.put("Table.gridColor", COLOR_BORDER);
            UIManager.put("Table.background", Color.WHITE);
            UIManager.put("Table.selectionBackground", COLOR_PRIMARY_LIGHT);
            UIManager.put("Table.selectionForeground", COLOR_PRIMARY_DARK);

            // JTableHeader global
            UIManager.put("TableHeader.height", 38);
            UIManager.put("TableHeader.font", new Font("Segoe UI", Font.BOLD, 13));
            UIManager.put("TableHeader.background", new Color(0xF1, 0xF5, 0xF9)); // Slate 100
            UIManager.put("TableHeader.foreground", COLOR_TEXT_DARK);
            UIManager.put("TableHeader.separatorColor", COLOR_BORDER);

            // Setel warna fokus input dan tombol accent
            UIManager.put("Component.focusColor", COLOR_PRIMARY);
            UIManager.put("Component.borderColor", COLOR_BORDER);
            UIManager.put("Button.focusedBackground", COLOR_PRIMARY_LIGHT);

            // Ganti font default aplikasi ke Segoe UI jika tersedia
            Font defaultFont = new Font("Segoe UI", Font.PLAIN, 13);
            java.util.Enumeration<Object> keys = UIManager.getDefaults().keys();
            while (keys.hasMoreElements()) {
                Object key = keys.nextElement();
                Object value = UIManager.get(key);
                if (value instanceof javax.swing.plaf.FontUIResource) {
                    UIManager.put(key, new javax.swing.plaf.FontUIResource(defaultFont));
                }
            }

        } catch (Exception e) {
            System.out.println("Gagal memuat Look & Feel FlatLaf: " + e.getMessage());
        }
    }

    /**
     * Menerapkan gaya visual pada JButton.
     */
    public static void styleButton(JButton button, boolean isPrimary) {
        button.setFont(FONT_BUTTON);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        if (isPrimary) {
            button.putClientProperty("JButton.buttonType", "accent");
            button.setBackground(COLOR_PRIMARY);
            button.setForeground(Color.WHITE);
        } else {
            button.setBackground(new Color(0xF1, 0xF5, 0xF9)); // Slate 100
            button.setForeground(COLOR_TEXT_DARK);
            button.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(COLOR_BORDER, 1, true),
                    BorderFactory.createEmptyBorder(4, 10, 4, 10)
            ));
        }
    }

    /**
     * Menerapkan gaya visual pada JButton untuk aksi berbahaya (seperti Hapus / Keluar).
     */
    public static void styleDangerButton(JButton button) {
        button.setFont(FONT_BUTTON);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.putClientProperty("JButton.buttonType", "accent");
        button.setBackground(new Color(0xEF, 0x44, 0x44)); // Red 500
        button.setForeground(Color.WHITE);
    }

    /**
     * Menerapkan gaya visual pada JTable.
     */
    public static void styleTable(JTable table) {
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setRowHeight(32);
        table.setGridColor(COLOR_BORDER);
        table.setShowHorizontalLines(true);
        table.setShowVerticalLines(false);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Menyelaraskan teks tabel di tengah kiri
        DefaultTableCellRenderer leftRenderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object val, boolean isSelected, boolean hasFocus, int r, int c) {
                super.getTableCellRendererComponent(t, val, isSelected, hasFocus, r, c);
                setBorder(new EmptyBorder(0, 10, 0, 10)); // padding
                return this;
            }
        };
        table.setDefaultRenderer(Object.class, leftRenderer);
        table.setDefaultRenderer(Integer.class, leftRenderer);
        table.setDefaultRenderer(Double.class, leftRenderer);
    }

    /**
     * Membuat Panel Header modern yang responsif dengan gradasi dinamis.
     */
    public static JPanel createHeaderPanel(String title, String subtitle, JFrame currentFrame, Runnable backAction) {
        JPanel headerPanel = new JPanel(new BorderLayout(10, 10)) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                // Gradasi dari Teal gelap ke Teal primer secara dinamis berdasarkan lebar panel saat ini
                GradientPaint gp = new GradientPaint(0, 0, COLOR_PRIMARY_DARK, getWidth(), 0, COLOR_PRIMARY);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        headerPanel.setPreferredSize(new Dimension(100, 70));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));

        // Panel Teks Judul & Subtitle
        JPanel textPanel = new JPanel(new GridLayout(2, 1, 2, 2));
        textPanel.setOpaque(false);

        JLabel lblTitle = new JLabel(title);
        lblTitle.setFont(FONT_TITLE);
        lblTitle.setForeground(Color.WHITE);
        textPanel.add(lblTitle);

        JLabel lblSub = new JLabel(subtitle);
        lblSub.setFont(FONT_SUBTITLE);
        lblSub.setForeground(new Color(0xCC, 0xFB, 0xF1)); // Teal terang
        textPanel.add(lblSub);

        headerPanel.add(textPanel, BorderLayout.CENTER);

        // Tombol Kembali
        if (backAction != null && currentFrame != null) {
            JButton btnBack = new JButton("← Kembali");
            styleButton(btnBack, false);
            btnBack.setBackground(COLOR_PRIMARY_DARK);
            btnBack.setForeground(Color.WHITE);
            btnBack.setBorder(BorderFactory.createLineBorder(new Color(0x14, 0xB8, 0xA6), 1, true));
            
            // Wrapper agar tombol berada di tengah vertikal
            JPanel btnWrapper = new JPanel(new GridBagLayout());
            btnWrapper.setOpaque(false);
            btnWrapper.add(btnBack);

            btnBack.addActionListener((ActionEvent e) -> {
                backAction.run();
                currentFrame.dispose();
            });
            headerPanel.add(btnWrapper, BorderLayout.EAST);
        }

        return headerPanel;
    }

    /**
     * Membuat panel Kartu Statistik (Stat Card) dengan bayangan halus dan tata letak yang bersih.
     */
    public static JPanel createStatCard(String titleText, String valText, int x, int y, int w, int h) {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Latar belakang putih dengan sudut membulat
                g2.setColor(Color.WHITE);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                
                // Border halus abu-abu
                g2.setColor(COLOR_BORDER);
                g2.setStroke(new BasicStroke(1));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 12, 12);
                
                // Indikator garis vertikal di sebelah kiri (Teal)
                g2.setColor(COLOR_PRIMARY);
                g2.fillRoundRect(0, 0, 5, getHeight(), 12, 12);
                g2.fillRect(3, 0, 2, getHeight()); // Merapikan bagian lengkung kiri
            }
        };
        card.setLayout(null);
        card.setBounds(x, y, w, h);
        card.setBackground(Color.WHITE);

        // Judul statistik (kecil, redup)
        JLabel lblTitle = new JLabel(titleText.toUpperCase());
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 10));
        lblTitle.setForeground(COLOR_TEXT_MUTED);
        lblTitle.setBounds(20, 15, w - 30, 15);
        card.add(lblTitle);

        // Nilai statistik (besar, bold)
        JLabel lblVal = new JLabel(valText);
        lblVal.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblVal.setForeground(COLOR_PRIMARY);
        lblVal.setBounds(20, 30, w - 30, 35);
        card.add(lblVal);

        return card;
    }
}
