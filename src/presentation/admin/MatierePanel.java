package presentation.admin;

import model.Matiere;
import service.MatiereService;
import service.impl.MatiereServiceImpl;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MatierePanel extends JPanel {
    private MatiereService service = new MatiereServiceImpl();
    private JTable table;
    private DefaultTableModel model;
    private JTextField txtCode, txtNom;
    private JButton btnAdd, btnUpdate, btnDelete, btnClear;
    private int selectedId = -1;

    public MatierePanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        model = new DefaultTableModel(new String[]{"ID", "Code", "Nom"}, 0) {
            public boolean isCellEditable(int row, int column) { return false; }
        };
        table = new JTable(model);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel form = new JPanel(new GridLayout(3, 2, 5, 5));
        form.setBorder(BorderFactory.createTitledBorder("Gestion des Matieres"));
        form.add(new JLabel("Code:")); txtCode = new JTextField(); form.add(txtCode);
        form.add(new JLabel("Nom:")); txtNom = new JTextField(); form.add(txtNom);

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
                txtCode.setText((String) model.getValueAt(table.getSelectedRow(), 1));
                txtNom.setText((String) model.getValueAt(table.getSelectedRow(), 2));
            }
        });

        btnAdd.addActionListener(e -> {
            Matiere m = new Matiere(0, txtCode.getText(), txtNom.getText());
            service.ajouter(m);
            loadData(); clear();
        });

        btnUpdate.addActionListener(e -> {
            if (selectedId == -1) return;
            Matiere m = new Matiere(selectedId, txtCode.getText(), txtNom.getText());
            service.modifier(m);
            loadData(); clear();
        });

        btnDelete.addActionListener(e -> {
            if (selectedId == -1) return;
            if (JOptionPane.showConfirmDialog(this, "Supprimer cette matiere ?") == JOptionPane.YES_OPTION) {
                service.supprimer(selectedId);
                loadData(); clear();
            }
        });

        btnClear.addActionListener(e -> clear());
        loadData();
    }

    private void loadData() {
        model.setRowCount(0);
        for (Matiere m : service.listerTous()) {
            model.addRow(new Object[]{m.getId(), m.getCode(), m.getNom()});
        }
    }

    private void clear() {
        selectedId = -1;
        txtCode.setText(""); txtNom.setText("");
        table.clearSelection();
    }
}
