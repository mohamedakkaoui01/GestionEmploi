package presentation.admin;

import model.Classe;
import service.ClasseService;
import service.impl.ClasseServiceImpl;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ClassePanel extends JPanel {
    private ClasseService service = new ClasseServiceImpl();
    private JTable table;
    private DefaultTableModel model;
    private JTextField txtNom, txtNiveau, txtFiliere;
    private JButton btnAdd, btnUpdate, btnDelete, btnClear;
    private int selectedId = -1;

    public ClassePanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        model = new DefaultTableModel(new String[]{"ID", "Nom", "Niveau", "Filiere"}, 0) {
            public boolean isCellEditable(int row, int column) { return false; }
        };
        table = new JTable(model);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel form = new JPanel(new GridLayout(4, 2, 5, 5));
        form.setBorder(BorderFactory.createTitledBorder("Gestion des Classes"));
        form.add(new JLabel("Nom:")); txtNom = new JTextField(); form.add(txtNom);
        form.add(new JLabel("Niveau:")); txtNiveau = new JTextField(); form.add(txtNiveau);
        form.add(new JLabel("Filiere:")); txtFiliere = new JTextField(); form.add(txtFiliere);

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
                txtNiveau.setText((String) model.getValueAt(table.getSelectedRow(), 2));
                txtFiliere.setText((String) model.getValueAt(table.getSelectedRow(), 3));
            }
        });

        btnAdd.addActionListener(e -> {
            Classe c = new Classe(0, txtNom.getText(), txtNiveau.getText(), txtFiliere.getText());
            service.ajouter(c);
            loadData(); clear();
        });

        btnUpdate.addActionListener(e -> {
            if (selectedId == -1) return;
            Classe c = new Classe(selectedId, txtNom.getText(), txtNiveau.getText(), txtFiliere.getText());
            service.modifier(c);
            loadData(); clear();
        });

        btnDelete.addActionListener(e -> {
            if (selectedId == -1) return;
            int confirm = JOptionPane.showConfirmDialog(this, "Supprimer cette classe ?");
            if (confirm == JOptionPane.YES_OPTION) {
                service.supprimer(selectedId);
                loadData(); clear();
            }
        });

        btnClear.addActionListener(e -> clear());
        loadData();
    }

    private void loadData() {
        model.setRowCount(0);
        List<Classe> list = service.listerTous();
        for (Classe c : list) {
            model.addRow(new Object[]{c.getId(), c.getNom(), c.getNiveau(), c.getFiliere()});
        }
    }

    private void clear() {
        selectedId = -1;
        txtNom.setText(""); txtNiveau.setText(""); txtFiliere.setText("");
        table.clearSelection();
    }
}

