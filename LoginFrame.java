package SchoolManagementSystem;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JComboBox<String> cmbUserType;
    private RoundedButton btnSubmit;
    private RoundedButton btnClose;

    // Default Login
    private static final String USERNAME = "admin";
    private static final String PASSWORD = "admin123";

    public LoginFrame() {

        setTitle("School Management System - Login");
        setSize(1133, 760);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        setJMenuBar(createMenuBar());

        GradientPanel background = new GradientPanel(new GridBagLayout(), UITheme.PINK_BG, UITheme.PINK_SOFT);
        background.add(buildCard());

        setContentPane(background);

        // Enter key triggers login from either field
        txtUsername.addActionListener(e -> login());
        txtPassword.addActionListener(e -> login());
    }

    // ============================================
    // Menu Bar - "About Project"
    // ============================================
    private JMenuBar createMenuBar() {

        JMenuBar menuBar = new JMenuBar();
        JMenu aboutMenu = new JMenu("About Project");

        JMenuItem infoItem = new JMenuItem("Project Info");
        infoItem.addActionListener(e -> JOptionPane.showMessageDialog(
                this,
                "School Management System\n" +
                        "A simple Java Swing application to manage students,\n" +
                        "attendance and academic records.\n\n" +
                        "Developed by Naveenkumar J",
                "About Project",
                JOptionPane.INFORMATION_MESSAGE
        ));

        aboutMenu.add(infoItem);
        menuBar.add(aboutMenu);

        return menuBar;
    }

    // ============================================
    // Centered white login card
    // ============================================
    private JPanel buildCard() {

        RoundedPanel card = new RoundedPanel(new GridBagLayout(), 28, Color.WHITE);
        card.setRoundedBorder(UITheme.CARD_BORDER, 1);
        card.setBorder(new EmptyBorder(34, 48, 34, 48));

        GridBagConstraints gc = new GridBagConstraints();
        gc.gridx = 0;
        gc.anchor = GridBagConstraints.CENTER;
        gc.fill = GridBagConstraints.HORIZONTAL;

        // Vector book icon (in place of the emoji that would not render
        // on machines without an emoji font installed) - centered above
        // the title so the whole card reads symmetrically.
        JLabel icon = new JLabel(IconFactory.book(46, UITheme.PINK_PRIMARY_DARK));
        icon.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel sysTitle = new JLabel("School Management System", SwingConstants.CENTER);
        sysTitle.setFont(UITheme.FONT_APP_TITLE);
        sysTitle.setForeground(UITheme.PINK_PRIMARY);

        JLabel pageTitle = new JLabel("Login Page", SwingConstants.CENTER);
        pageTitle.setFont(UITheme.FONT_TITLE);
        pageTitle.setForeground(UITheme.TEXT_DARK);

        txtUsername = new JTextField();
        txtPassword = new JPasswordField();
        cmbUserType = new JComboBox<>(new String[]{"Admin", "Teacher", "Staff"});

        styleField(txtUsername);
        styleField(txtPassword);
        styleCombo(cmbUserType);

        btnSubmit = new RoundedButton("SUBMIT", UITheme.PINK_PRIMARY);
        btnSubmit.setIcon(IconFactory.arrowRight(16, Color.WHITE));
        btnSubmit.setIconTextGap(8);
        btnSubmit.setPreferredSize(new Dimension(150, 42));
        btnSubmit.addActionListener(e -> login());

        btnClose = new RoundedButton("CLOSE", Color.WHITE);
        btnClose.setIcon(IconFactory.close(14, UITheme.PINK_PRIMARY_DARK));
        btnClose.setIconTextGap(8);
        btnClose.setPreferredSize(new Dimension(150, 42));
        btnClose.setForeground(UITheme.PINK_PRIMARY_DARK);
        btnClose.addActionListener(e -> System.exit(0));

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        buttons.setOpaque(false);
        buttons.add(btnSubmit);
        buttons.add(btnClose);

        int y = 0;

        gc.gridy = y++;
        gc.insets = new Insets(0, 0, 8, 0);
        card.add(icon, gc);

        gc.gridy = y++;
        gc.insets = new Insets(0, 0, 4, 0);
        card.add(sysTitle, gc);

        gc.gridy = y++;
        gc.insets = new Insets(0, 0, 24, 0);
        card.add(pageTitle, gc);

        gc.gridy = y++;
        gc.insets = new Insets(0, 0, 4, 0);
        card.add(fieldLabel("User name"), gc);

        gc.gridy = y++;
        gc.insets = new Insets(0, 0, 16, 0);
        card.add(txtUsername, gc);

        gc.gridy = y++;
        gc.insets = new Insets(0, 0, 4, 0);
        card.add(fieldLabel("Password"), gc);

        gc.gridy = y++;
        gc.insets = new Insets(0, 0, 16, 0);
        card.add(txtPassword, gc);

        gc.gridy = y++;
        gc.insets = new Insets(0, 0, 4, 0);
        card.add(fieldLabel("User Type"), gc);

        gc.gridy = y++;
        gc.insets = new Insets(0, 0, 28, 0);
        card.add(cmbUserType, gc);

        gc.gridy = y++;
        gc.insets = new Insets(0, 0, 0, 0);
        card.add(buttons, gc);

        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setOpaque(false);
        wrapper.add(card);

        return wrapper;
    }

    private JLabel fieldLabel(String text) {
        JLabel lbl = new JLabel(text, SwingConstants.LEFT);
        lbl.setFont(UITheme.FONT_LABEL);
        lbl.setForeground(UITheme.TEXT_MUTED);
        return lbl;
    }

    private void styleField(JTextField field) {
        field.setFont(UITheme.FONT_FIELD);
        field.setPreferredSize(new Dimension(320, 38));
        field.setBackground(Color.WHITE);
        field.setForeground(UITheme.TEXT_DARK);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UITheme.CARD_BORDER, 1, true),
                BorderFactory.createEmptyBorder(6, 12, 6, 12)));
    }

    private void styleCombo(JComboBox<String> combo) {
        combo.setFont(UITheme.FONT_FIELD);
        combo.setPreferredSize(new Dimension(320, 38));
        combo.setBackground(Color.WHITE);
        combo.setForeground(UITheme.TEXT_DARK);
    }

    private void login() {

        String username = txtUsername.getText().trim();
        String password = String.valueOf(txtPassword.getPassword());

        if (username.isEmpty() || password.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Please enter both username and password.",
                    "Missing Information",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (username.equals(USERNAME) && password.equals(PASSWORD)) {

            JOptionPane.showMessageDialog(this, "Login Successful!");

            dispose();

            SwingUtilities.invokeLater(() -> new SchoolDashboard().setVisible(true));

        } else {

            JOptionPane.showMessageDialog(this,
                    "Invalid Username or Password!",
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE);

            txtPassword.setText("");
            txtPassword.requestFocus();

        }
    }
}
