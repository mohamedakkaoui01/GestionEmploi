package presentation.admin;

import model.Utilisateur;
import presentation.LoginFrame;
import javax.swing.*;
import java.awt.*;

public class AdminMainFrame extends JFrame {
    private Utilisateur currentUser;

    public AdminMainFrame(Utilisateur user) {
        this.currentUser = user;
        setTitle("EMSI - Espace Administrateur | " + user.getNomAffichage());
        setSize(1200, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JMenuBar menuBar = new JMenuBar();
        JMenu menuFichier = new JMenu("Fichier");
        JMenuItem itemDeconnexion = new JMenuItem("Deconnexion");
        JMenuItem itemQuitter = new JMenuItem("Quitter");
        itemDeconnexion.addActionListener(e -> { dispose(); new LoginFrame().setVisible(true); });
        itemQuitter.addActionListener(e -> System.exit(0));
        menuFichier.add(itemDeconnexion); menuFichier.add(itemQuitter);
        menuBar.add(menuFichier);
        setJMenuBar(menuBar);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Classes", new ClassePanel());
        tabs.addTab("Matieres", new MatierePanel());
        tabs.addTab("Professeurs", new ProfesseurPanel());
        tabs.addTab("Salles", new SallePanel());
        tabs.addTab("Emploi du Temps", new EmploiDuTempsPanel());
        tabs.addTab("Utilisateurs", new UtilisateurPanel());
        add(tabs, BorderLayout.CENTER);

        JLabel status = new JLabel("  Connecte en tant que: " + user.getNomAffichage() + " [ADMIN]");
        status.setBorder(BorderFactory.createEtchedBorder());
        add(status, BorderLayout.SOUTH);
    }
}

