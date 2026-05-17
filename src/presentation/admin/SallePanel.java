package presentation.admin;

import model.Salle;
import service.SalleService;
import service.impl.SalleServiceImpl;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class SallePanel extends JPanel {
    private SalleService service = new SalleServiceImpl();
    private JTable table;
    private DefaultTableModel model;
    private JTextField txtNumero, txtType;
    private JButton btnAdd, btnUpdate, btnDelete, btnClear;
    private int selectedId = -1;

    public SallePanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        model = new DefaultTableModel(new String[]{"ID", "Numero", "Type"}, 0) {
            public boolean isCellEditable(int row, int column) { return false; }
        };
        table = new JTable(model);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel form = new JPanel(new GridLayout(3, 2, 5, 5));
        form.setBorder(BorderFactory.createTitledBorder("Gestion des Salles"));
        form.add(new JLabel("Numero:")); txtNumero = new JTextField(); form.add(txtNumero);
        form.add(new JLabel("Type (Cours/TP/TD):")); txtType = new JTextField(); form.add(txtType);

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
                txtNumero.setText((String) model.getValueAt(table.getSelectedRow(), 1));
                txtType.setText((String) model.getValueAt(table.getSelectedRow(), 2));
            }
        });

        btnAdd.addActionListener(e -> {
            Salle s = new Salle(0, txtNumero.getText(), txtType.getText());
            service.ajouter(s);
            loadData(); clear();
        });

        btnUpdate.addActionListener(e -> {
            if (selectedId == -1) return;
            Salle s = new Salle(selectedId, txtNumero.getText(), txtType.getText());
            service.modifier(s);
            loadData(); clear();
        });

        btnDelete.addActionListener(e -> {
            if (selectedId == -1) return;
            if (JOptionPane.showConfirmDialog(this, "Supprimer cette salle ?") == JOptionPane.YES_OPTION) {
                service.supprimer(selectedId);
                loadData(); clear();
            }
        });

        btnClear.addActionListener(e -> clear());
        loadData();
    }

    private void loadData() {
        model.setRowCount(0);
        for (Salle s : service.listerToutes()) {
            model.addRow(new Object[]{s.getId(), s.getNumero(), s.getType()});
        }
    }

    private void clear() {
        selectedId = -1;
        txtNumero.setText(""); txtType.setText("");
        table.clearSelection();
    }
}

