package presentation.admin;

import model.*;
import service.*;
import service.impl.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class UtilisateurPanel extends JPanel {
    private UtilisateurService userService = new UtilisateurServiceImpl();
    private ProfesseurService profService = new ProfesseurServiceImpl();
    private ClasseService classeService = new ClasseServiceImpl();
    private JTable table;
    private DefaultTableModel model;
    private JTextField txtUsername, txtPassword, txtNom;
    private JComboBox<String> cbRole;
    private JComboBox<Professeur> cbProf;
    private JComboBox<Classe> cbClasse;
    private JButton btnAdd, btnUpdate, btnDelete, btnClear;
    private int selectedId = -1;
    private String[] roles = {"ADMIN", "PROFESSEUR", "ETUDIANT"};

    public UtilisateurPanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        model = new DefaultTableModel(new String[]{"ID", "Username", "Role", "Nom Affichage", "Professeur ID", "Classe ID"}, 0) {
            public boolean isCellEditable(int row, int column) { return false; }
        };
        table = new JTable(model);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel form = new JPanel(new GridLayout(7, 2, 5, 5));
        form.setBorder(BorderFactory.createTitledBorder("Gestion des Comptes Utilisateurs"));
        txtUsername = new JTextField(); txtPassword = new JTextField(); txtNom = new JTextField();
        cbRole = new JComboBox<>(roles);
        cbProf = new JComboBox<>(); cbClasse = new JComboBox<>();
        cbProf.addItem(null); cbClasse.addItem(null);
        for (Professeur p : profService.listerTous()) cbProf.addItem(p);
        for (Classe c : classeService.listerTous()) cbClasse.addItem(c);

        form.add(new JLabel("Username:")); form.add(txtUsername);
        form.add(new JLabel("Password:")); form.add(txtPassword);
        form.add(new JLabel("Role:")); form.add(cbRole);
        form.add(new JLabel("Nom Affichage:")); form.add(txtNom);
        form.add(new JLabel("Professeur (optionnel):")); form.add(cbProf);
        form.add(new JLabel("Classe (optionnel):")); form.add(cbClasse);

        JPanel btnPanel = new JPanel(new FlowLayout());
        btnAdd = new JButton("Ajouter"); btnUpdate = new JButton("Modifier");
        btnDelete = new JButton("Supprimer"); btnClear = new JButton("Vider");
        btnPanel.add(btnAdd); btnPanel.add(btnUpdate); btnPanel.add(btnDelete); btnPanel.add(btnClear);
        form.add(btnPanel);
        add(form, BorderLayout.SOUTH);

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
                selectedId = (int) model.getValueAt(table.getSelectedRow(), 0);
                txtUsername.setText((String) model.getValueAt(table.getSelectedRow(), 1));
                cbRole.setSelectedItem(model.getValueAt(table.getSelectedRow(), 2));
                txtNom.setText((String) model.getValueAt(table.getSelectedRow(), 3));
            }
        });

        btnAdd.addActionListener(e -> ajouter());
        btnUpdate.addActionListener(e -> modifier());
        btnDelete.addActionListener(e -> supprimer());
        btnClear.addActionListener(e -> clear());
        loadData();
    }

    private void ajouter() {
        try {
            Utilisateur u = buildUser();
            userService.ajouter(u);
            loadData(); clear();
        } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Erreur: " + ex.getMessage()); }
    }
    private void modifier() {
        if (selectedId == -1) return;
        try {
            Utilisateur u = buildUser(); u.setId(selectedId);
            userService.modifier(u);
            loadData(); clear();
        } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Erreur: " + ex.getMessage()); }
    }
    private void supprimer() {
        if (selectedId == -1) return;
        if (JOptionPane.showConfirmDialog(this, "Supprimer cet utilisateur ?") == JOptionPane.YES_OPTION) {
            userService.supprimer(selectedId); loadData(); clear();
        }
    }
    private Utilisateur buildUser() {
        Utilisateur u = new Utilisateur();
        u.setUsername(txtUsername.getText());
        u.setPassword(txtPassword.getText());
        u.setRole((String) cbRole.getSelectedItem());
        u.setNomAffichage(txtNom.getText());
        Professeur p = (Professeur) cbProf.getSelectedItem();
        if (p != null) u.setProfesseurId(p.getId());
        Classe c = (Classe) cbClasse.getSelectedItem();
        if (c != null) u.setClasseId(c.getId());
        return u;
    }
    private void loadData() {
        model.setRowCount(0);
        for (Utilisateur u : userService.listerTous()) {
            model.addRow(new Object[]{u.getId(), u.getUsername(), u.getRole(), u.getNomAffichage(), u.getProfesseurId(), u.getClasseId()});
        }
    }
    private void clear() {
        selectedId = -1; table.clearSelection();
        txtUsername.setText(""); txtPassword.setText(""); txtNom.setText("");
        cbRole.setSelectedIndex(0); cbProf.setSelectedIndex(0); cbClasse.setSelectedIndex(0);
    }
}

