package presentation.admin;

import model.*;
import service.*;
import service.impl.*;
import dao.CreneauDAO;
import dao.impl.CreneauDAOImpl;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Time;
import java.time.LocalTime;
import java.util.List;

public class EmploiDuTempsPanel extends JPanel {
    private EmploiDuTempsService edtService = new EmploiDuTempsServiceImpl();
    private ClasseService classeService = new ClasseServiceImpl();
    private MatiereService matiereService = new MatiereServiceImpl();
    private ProfesseurService profService = new ProfesseurServiceImpl();
    private SalleService salleService = new SalleServiceImpl();
    private CreneauDAO creneauDAO = new CreneauDAOImpl();

    private JTable table;
    private DefaultTableModel model;
    private JComboBox<Classe> cbClasse;
    private JComboBox<Matiere> cbMatiere;
    private JComboBox<Professeur> cbProf;
    private JComboBox<Salle> cbSalle;
    private JComboBox<String> cbJour;
    private JTextField txtHeureDebut, txtHeureFin, txtLibelle;
    private JButton btnAdd, btnUpdate, btnDelete, btnClear;
    private int selectedId = -1;
    private String[] jours = {"LUNDI", "MARDI", "MERCREDI", "JEUDI", "VENDREDI", "SAMEDI"};

    public EmploiDuTempsPanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // ===== TABLE (top) =====
        model = new DefaultTableModel(new String[]{"ID", "Classe", "Matiere", "Professeur", "Salle", "Jour", "Creneau"}, 0) {
            public boolean isCellEditable(int row, int column) { return false; }
        };
        table = new JTable(model);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setRowHeight(22);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // ===== FORM (bottom) =====
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder("Planification Cours"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Row 0
        cbClasse = new JComboBox<>();
        cbMatiere = new JComboBox<>();
        addFormRow(form, gbc, 0, 0, "Classe:", cbClasse);
        addFormRow(form, gbc, 2, 0, "Matiere:", cbMatiere);

        // Row 1
        cbProf = new JComboBox<>();
        cbSalle = new JComboBox<>();
        addFormRow(form, gbc, 0, 1, "Professeur:", cbProf);
        addFormRow(form, gbc, 2, 1, "Salle:", cbSalle);

        // Row 2
        cbJour = new JComboBox<>(jours);
        txtHeureDebut = new JTextField("08:30", 8);
        addFormRow(form, gbc, 0, 2, "Jour:", cbJour);
        addFormRow(form, gbc, 2, 2, "Heure Debut:", txtHeureDebut);

        // Row 3
        txtHeureFin = new JTextField("10:00", 8);
        txtLibelle = new JTextField("08h30 - 10h00", 15);
        addFormRow(form, gbc, 0, 3, "Heure Fin:", txtHeureFin);
        addFormRow(form, gbc, 2, 3, "Libelle:", txtLibelle);

        // Row 4 - Buttons (span all columns)
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        btnAdd = new JButton("Ajouter");
        btnUpdate = new JButton("Modifier");
        btnDelete = new JButton("Supprimer");
        btnClear = new JButton("Vider");
        btnPanel.add(btnAdd);
        btnPanel.add(btnUpdate);
        btnPanel.add(btnDelete);
        btnPanel.add(btnClear);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 4;
        gbc.anchor = GridBagConstraints.CENTER;
        form.add(btnPanel, gbc);

        add(form, BorderLayout.SOUTH);

        loadCombos();

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
                selectedId = (int) model.getValueAt(table.getSelectedRow(), 0);
                setComboSelection(cbClasse, (String) model.getValueAt(table.getSelectedRow(), 1));
                setComboSelection(cbMatiere, (String) model.getValueAt(table.getSelectedRow(), 2));
                setComboSelection(cbProf, (String) model.getValueAt(table.getSelectedRow(), 3));
                setComboSelection(cbSalle, (String) model.getValueAt(table.getSelectedRow(), 4));
                cbJour.setSelectedItem(model.getValueAt(table.getSelectedRow(), 5));
                parseCreneauText((String) model.getValueAt(table.getSelectedRow(), 6));
            }
        });

        btnAdd.addActionListener(e -> ajouter());
        btnUpdate.addActionListener(e -> modifier());
        btnDelete.addActionListener(e -> supprimer());
        btnClear.addActionListener(e -> clear());
        loadData();
    }

    private void addFormRow(JPanel panel, GridBagConstraints gbc, int gridx, int gridy, String labelText, JComponent field) {
        gbc.gridx = gridx;
        gbc.gridy = gridy;
        gbc.gridwidth = 1;
        gbc.weightx = 0;
        gbc.anchor = GridBagConstraints.EAST;
        panel.add(new JLabel(labelText), gbc);

        gbc.gridx = gridx + 1;
        gbc.weightx = 1.0;
        gbc.anchor = GridBagConstraints.WEST;
        panel.add(field, gbc);
    }

    private void parseCreneauText(String text) {
        if (text == null || text.isEmpty()) return;
        try {
            String[] parts = text.split(" - ");
            if (parts.length >= 2) {
                txtHeureDebut.setText(parts[0].trim().replace("h", ":"));
                String finPart = parts[1].trim().split(" ")[0];
                txtHeureFin.setText(finPart.replace("h", ":"));
                txtLibelle.setText(text);
            }
        } catch (Exception ex) { /* ignore */ }
    }

    private void loadCombos() {
        cbClasse.removeAllItems(); for (Classe c : classeService.listerTous()) cbClasse.addItem(c);
        cbMatiere.removeAllItems(); for (Matiere m : matiereService.listerTous()) cbMatiere.addItem(m);
        cbProf.removeAllItems(); for (Professeur p : profService.listerTous()) cbProf.addItem(p);
        cbSalle.removeAllItems(); for (Salle s : salleService.listerToutes()) cbSalle.addItem(s);
    }

    private void setComboSelection(JComboBox<?> combo, String text) {
        for (int i = 0; i < combo.getItemCount(); i++) {
            if (combo.getItemAt(i).toString().equals(text)) { combo.setSelectedIndex(i); return; }
        }
    }

    private int getOrCreateCreneau() {
        try {
            String hd = txtHeureDebut.getText().trim();
            String hf = txtHeureFin.getText().trim();
            String lib = txtLibelle.getText().trim();

            if (!hd.contains(":")) hd = hd.substring(0,2) + ":" + hd.substring(2);
            if (!hf.contains(":")) hf = hf.substring(0,2) + ":" + hf.substring(2);

            LocalTime debut = LocalTime.parse(hd);
            LocalTime fin = LocalTime.parse(hf);

            for (Creneau c : creneauDAO.findAll()) {
                if (c.getHeureDebut().equals(debut) && c.getHeureFin().equals(fin)) {
                    return c.getId();
                }
            }

            String sql = "INSERT INTO creneau (heure_debut, heure_fin, libelle) VALUES (?, ?, ?)";
            try (java.sql.Connection con = util.DatabaseConnection.getInstance().getConnection();
                 java.sql.PreparedStatement ps = con.prepareStatement(sql, java.sql.Statement.RETURN_GENERATED_KEYS)) {
                ps.setTime(1, Time.valueOf(debut));
                ps.setTime(2, Time.valueOf(fin));
                ps.setString(3, lib.isEmpty() ? hd + " - " + hf : lib);
                ps.executeUpdate();
                java.sql.ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) return rs.getInt(1);
            }
        } catch (Exception ex) { ex.printStackTrace(); }
        return -1;
    }

    private void ajouter() {
        try {
            int creneauId = getOrCreateCreneau();
            if (creneauId == -1) { JOptionPane.showMessageDialog(this, "Erreur creneau"); return; }
            EmploiDuTemps e = buildEntity(creneauId);
            edtService.ajouter(e);
            loadData(); clear();
        } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Erreur (conflit probable): " + ex.getMessage()); }
    }

    private void modifier() {
        if (selectedId == -1) return;
        try {
            int creneauId = getOrCreateCreneau();
            if (creneauId == -1) { JOptionPane.showMessageDialog(this, "Erreur creneau"); return; }
            EmploiDuTemps e = buildEntity(creneauId);
            e.setId(selectedId);
            edtService.modifier(e);
            loadData(); clear();
        } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Erreur (conflit probable): " + ex.getMessage()); }
    }

    private void supprimer() {
        if (selectedId == -1) return;
        if (JOptionPane.showConfirmDialog(this, "Supprimer cette seance ?") == JOptionPane.YES_OPTION) {
            edtService.supprimer(selectedId); loadData(); clear();
        }
    }

    private EmploiDuTemps buildEntity(int creneauId) {
        EmploiDuTemps e = new EmploiDuTemps();
        e.setClasseId(((Classe) cbClasse.getSelectedItem()).getId());
        e.setMatiereId(((Matiere) cbMatiere.getSelectedItem()).getId());
        e.setProfesseurId(((Professeur) cbProf.getSelectedItem()).getId());
        e.setSalleId(((Salle) cbSalle.getSelectedItem()).getId());
        e.setJour((String) cbJour.getSelectedItem());
        e.setCreneauId(creneauId);
        return e;
    }

    private void loadData() {
        model.setRowCount(0);
        for (EmploiDuTemps e : edtService.listerTous()) {
            model.addRow(new Object[]{e.getId(), e.getClasseNom(), e.getMatiereNom(), e.getProfesseurNom(), e.getSalleNumero(), e.getJour(), e.getCreneauLibelle()});
        }
    }

    private void clear() {
        selectedId = -1; table.clearSelection();
        if (cbClasse.getItemCount() > 0) cbClasse.setSelectedIndex(0);
        if (cbMatiere.getItemCount() > 0) cbMatiere.setSelectedIndex(0);
        if (cbProf.getItemCount() > 0) cbProf.setSelectedIndex(0);
        if (cbSalle.getItemCount() > 0) cbSalle.setSelectedIndex(0);
        cbJour.setSelectedIndex(0);
        txtHeureDebut.setText("08:30"); txtHeureFin.setText("10:00"); txtLibelle.setText("08h30 - 10h00");
    }
}