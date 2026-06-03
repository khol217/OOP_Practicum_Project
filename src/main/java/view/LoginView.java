package view;

import controller.LoginController;
import helper.Validator;
import model.User;
import helper.Session;
import helper.UIHelper;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class LoginView extends JFrame {

    private JLabel lblUsername;
    private JLabel lblPassword;
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;
    private JButton btnExit;

    LoginController controller = new LoginController();

    public LoginView(){
        initComponents();
    }

    private void initComponents(){
        setTitle("Login Sistem MBG");
        setSize(400, 320);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(new BorderLayout());

        //----------------------------------
        // HEADER PANEL
        //----------------------------------
        JPanel headerPanel = UIHelper.createHeaderPanel(
                "LOGIN SISTEM MBG",
                "Program Makan Bergizi Gratis",
                null,
                null
        );
        add(headerPanel, BorderLayout.NORTH);

        //----------------------------------
        // MAIN CONTENT PANEL (GridBagLayout)
        //----------------------------------
        JPanel contentPanel = new JPanel(new GridBagLayout());
        contentPanel.setBackground(UIHelper.COLOR_BG_LIGHT);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 10, 40));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 5, 8, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Username Label
        lblUsername = new JLabel("Username");
        lblUsername.setFont(UIHelper.FONT_LABEL);
        lblUsername.setForeground(UIHelper.COLOR_TEXT_DARK);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.0;
        contentPanel.add(lblUsername, gbc);

        // Username TextField
        txtUsername = new JTextField();
        txtUsername.setFont(UIHelper.FONT_FIELD);
        txtUsername.setPreferredSize(new Dimension(180, 28));
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        contentPanel.add(txtUsername, gbc);

        // Password Label
        lblPassword = new JLabel("Password");
        lblPassword.setFont(UIHelper.FONT_LABEL);
        lblPassword.setForeground(UIHelper.COLOR_TEXT_DARK);
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.0;
        contentPanel.add(lblPassword, gbc);

        // Password Field
        txtPassword = new JPasswordField();
        txtPassword.setFont(UIHelper.FONT_FIELD);
        txtPassword.setPreferredSize(new Dimension(180, 28));
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        contentPanel.add(txtPassword, gbc);

        add(contentPanel, BorderLayout.CENTER);

        //----------------------------------
        // BUTTON PANEL
        //----------------------------------
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        btnPanel.setBackground(UIHelper.COLOR_BG_LIGHT);
        btnPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));

        btnLogin = new JButton("MASUK");
        UIHelper.styleButton(btnLogin, true);
        btnLogin.setPreferredSize(new Dimension(110, 35));

        btnExit = new JButton("KELUAR");
        UIHelper.styleButton(btnExit, false);
        btnExit.setPreferredSize(new Dimension(110, 35));

        btnPanel.add(btnLogin);
        btnPanel.add(btnExit);

        add(btnPanel, BorderLayout.SOUTH);

        //----------------------------------
        // EVENT LISTENERS
        //----------------------------------
        btnLogin.addActionListener((ActionEvent e) -> login());
        btnExit.addActionListener(e -> System.exit(0));

        setVisible(true);
    }

    private void login(){
        String username = txtUsername.getText();
        String password = String.valueOf(txtPassword.getPassword());

        if (Validator.isEmpty(username) || Validator.isEmpty(password)) {
            JOptionPane.showMessageDialog(this, "Username / Password kosong");
            return;
        }

        User user = controller.login(username, password);

        if (user != null) {
            Session.setUser(user);
            JOptionPane.showMessageDialog(this, "Login berhasil\nRole : " + user.getRole());
            new DashboardView();
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Login gagal");
        }
    }

    public static void main(String[] args) {
        new LoginView();
    }
}
