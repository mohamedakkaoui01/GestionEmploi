package presentation;

import model.Utilisateur;
import service.AuthService;
import presentation.admin.AdminMainFrame;
import presentation.professeur.ProfesseurMainFrame;
import presentation.etudiant.EtudiantMainFrame;
import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {
    private AuthService authService = new AuthService();
    private JTextField txtUsername;
    private JPasswordField txtPassword;

    public LoginFrame() {
        setTitle("EMSI - Connexion");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel lblTitle = new JLabel("Gestion des Emplois du Temps", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));
        lblTitle.setForeground(new Color(0, 102, 153));
        mainPanel.add(lblTitle, BorderLayout.NORTH);

       
        JPanel form = new JPanel(new GridLayout(4, 1, 10, 10));
        form.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));

        JLabel lblUser = new JLabel("Nom d'utilisateur :");
        txtUsername = new JTextField();
        JLabel lblPass = new JLabel("Mot de passe :");
        txtPassword = new JPasswordField();

        form.add(lblUser); form.add(txtUsername);
        form.add(lblPass); form.add(txtPassword);

        mainPanel.add(form, BorderLayout.CENTER);

        // Buttons
        JPanel btnPanel = new JPanel(new FlowLayout());
        JButton btnLogin = new JButton("Se connecter");
        btnLogin.setBackground(new Color(0, 102, 153));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFocusPainted(false);
        btnPanel.add(btnLogin);
        mainPanel.add(btnPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // Login action
        btnLogin.addActionListener(e -> doLogin());
        txtPassword.addActionListener(e -> doLogin());
    }

    private void doLogin() {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Veuillez remplir tous les champs !", "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Utilisateur user = authService.login(username, password);
        if (user == null) {
            JOptionPane.showMessageDialog(this, "Nom d'utilisateur ou mot de passe incorrect !", "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }

        this.dispose();

        if (user.isAdmin()) {
            new AdminMainFrame(user).setVisible(true);
        } else if (user.isProfesseur()) {
            new ProfesseurMainFrame(user).setVisible(true);
        } else if (user.isEtudiant()) {
            new EtudiantMainFrame(user).setVisible(true);
        }
    }
}

