package presentation.admin;

import model.Professeur;
import service.ProfesseurService;
import service.impl.ProfesseurServiceImpl;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ProfesseurPanel extends JPanel {
    private ProfesseurService service = new ProfesseurServiceImpl();
    private JTable table;
    private DefaultTableModel model;
    private JTextField txtNom, txtPrenom, txtEmail, txtSpec;
    private JButton btnAdd, btnUpdate, btnDelete, btnClear;
    private int selectedId = -1;

    public ProfesseurPanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        model = new DefaultTableModel(new String[]{"ID", "Nom", "Prenom", "Email", "Specialite"}, 0) {
            public boolean isCellEditable(int row, int column) { return false; }
        };
        table = new JTable(model);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel form = new JPanel(new GridLayout(5, 2, 5, 5));
        form.setBorder(BorderFactory.createTitledBorder("Gestion des Professeurs"));
        form.add(new JLabel("Nom:")); txtNom = new JTextField(); form.add(txtNom);
        form.add(new JLabel("Prenom:")); txtPrenom = new JTextField(); form.add(txtPrenom);
        form.add(new JLabel("Email:")); txtEmail = new JTextField(); form.add(txtEmail);
        form.add(new JLabel("Specialite:")); txtSpec = new JTextField(); form.add(txtSpec);

        JPanel btnPanel = new JPanel(new FlowLayout());
        btnAdd = new JButton("Ajouter");
        btnUpdate = new JButton("Modifier");
        btnDelete = new JButton("Supprimer");
        btnClear = new JButton("Vider");
        btnPanel.add(btnAdd); btnPanel.add(btnUpdate); btnPanel.add(btnDelete); btnPanel.add(btnClear);
        form.add(btnPanel);

        add(form, BorderLayout.SOUTH);

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
                selectedId = (int) model.getValueAt(table.getSelectedRow(), 0);
                txtNom.setText((String) model.getValueAt(table.getSelectedRow(), 1));
                txtPrenom.setText((String) model.getValueAt(table.getSelectedRow(), 2));
                txtEmail.setText((String) model.getValueAt(table.getSelectedRow(), 3));
                txtSpec.setText((String) model.getValueAt(table.getSelectedRow(), 4));
            }
        });

        btnAdd.addActionListener(e -> {
            Professeur p = new Professeur(0, txtNom.getText(), txtPrenom.getText(), txtEmail.getText(), txtSpec.getText());
            service.ajouter(p);
            loadData(); clear();
        });

        btnUpdate.addActionListener(e -> {
            if (selectedId == -1) return;
            Professeur p = new Professeur(selectedId, txtNom.getText(), txtPrenom.getText(), txtEmail.getText(), txtSpec.getText());
            service.modifier(p);
            loadData(); clear();
        });

        btnDelete.addActionListener(e -> {
            if (selectedId == -1) return;
            if (JOptionPane.showConfirmDialog(this, "Supprimer ce professeur ?") == JOptionPane.YES_OPTION) {
                service.supprimer(selectedId);
                loadData(); clear();
            }
        });

        btnClear.addActionListener(e -> clear());
        loadData();
    }

    private void loadData() {
        model.setRowCount(0);
        for (Professeur p : service.listerTous()) {
            model.addRow(new Object[]{p.getId(), p.getNom(), p.getPrenom(), p.getEmail(), p.getSpecialite()});
        }
    }

    private void clear() {
        selectedId = -1;
        txtNom.setText(""); txtPrenom.setText(""); txtEmail.setText(""); txtSpec.setText("");
        table.clearSelection();
    }
}

