package presentation.etudiant;

import model.EmploiDuTemps;
import model.Utilisateur;
import presentation.LoginFrame;
import service.EmploiDuTempsService;
import service.impl.EmploiDuTempsServiceImpl;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EtudiantMainFrame extends JFrame {
    private Utilisateur currentUser;
    private EmploiDuTempsService edtService = new EmploiDuTempsServiceImpl();
    private JTable table;
    private DefaultTableModel model;
    private String[] jours = {"LUNDI", "MARDI", "MERCREDI", "JEUDI", "VENDREDI", "SAMEDI"};
    private String[] creneaux = {"08h30 - 10h00", "10h15 - 11h45", "13h15 - 14h45", "15h00 - 16h30", "16h45 - 18h15"};

    public EtudiantMainFrame(Utilisateur user) {
        this.currentUser = user;
        setTitle("EMSI - Espace Etudiant | " + user.getNomAffichage());
        setSize(1200, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Fichier");
        JMenuItem itemDeconnexion = new JMenuItem("Deconnexion");
        JMenuItem itemQuitter = new JMenuItem("Quitter");
        itemDeconnexion.addActionListener(e -> { dispose(); new LoginFrame().setVisible(true); });
        itemQuitter.addActionListener(e -> System.exit(0));
        menu.add(itemDeconnexion); menu.add(itemQuitter);
        menuBar.add(menu);
        setJMenuBar(menuBar);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel lblTitle = new JLabel("Mon Emploi du Temps - " + user.getNomAffichage(), SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitle.setForeground(new Color(0, 102, 153));
        mainPanel.add(lblTitle, BorderLayout.NORTH);

        // Grid: rows = days, cols = time slots + 1 (day label)
        String[] columnNames = new String[creneaux.length + 1];
        columnNames[0] = "JOUR / HEURE";
        System.arraycopy(creneaux, 0, columnNames, 1, creneaux.length);

        model = new DefaultTableModel(columnNames, jours.length) {
            public boolean isCellEditable(int row, int column) { return false; }
        };
        table = new JTable(model);
        table.setFont(new Font("Arial", Font.PLAIN, 12));
        table.setRowHeight(60);
        table.getColumnModel().getColumn(0).setPreferredWidth(100);
        for (int i = 1; i < columnNames.length; i++) {
            table.getColumnModel().getColumn(i).setPreferredWidth(200);
        }

        // Set day labels in first column
        for (int i = 0; i < jours.length; i++) {
            model.setValueAt(jours[i], i, 0);
        }

        // Custom renderer for cells
        table.setDefaultRenderer(Object.class, new TimetableCellRenderer());

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        mainPanel.add(scroll, BorderLayout.CENTER);

        JLabel status = new JLabel("  Connecte en tant que: " + user.getNomAffichage() + " [ETUDIANT]");
        status.setBorder(BorderFactory.createEtchedBorder());
        mainPanel.add(status, BorderLayout.SOUTH);

        add(mainPanel);
        loadData();
    }

    private void loadData() {
        // Clear all cells except first column
        for (int r = 0; r < jours.length; r++) {
            for (int c = 1; c <= creneaux.length; c++) {
                model.setValueAt(null, r, c);
            }
        }

        if (currentUser.getClasseId() == null) {
            JOptionPane.showMessageDialog(this, "Aucune classe associee a ce compte.");
            return;
        }

        List<EmploiDuTemps> list = edtService.listerParClasse(currentUser.getClasseId());
        if (list.isEmpty()) return;

        for (EmploiDuTemps e : list) {
            int row = getJourIndex(e.getJour());
            int col = getCreneauIndex(e.getCreneauLibelle());
            if (row >= 0 && col >= 0) {
                String cellText = "<html><center><b>" + e.getMatiereNom() + "</b><br>" +
                                  e.getProfesseurNom() + "<br>" +
                                  e.getSalleNumero() + "</center></html>";
                model.setValueAt(cellText, row, col + 1); 
            }
        }
    }

    private int getJourIndex(String jour) {
        for (int i = 0; i < jours.length; i++) {
            if (jours[i].equals(jour)) return i;
        }
        return -1;
    }

    private int getCreneauIndex(String libelle) {
        if (libelle == null) return -1;
        String clean = libelle.toLowerCase().replace(" ", "").replace("h", ":");
        for (int i = 0; i < creneaux.length; i++) {
            String ref = creneaux[i].toLowerCase().replace(" ", "").replace("h", ":");
            if (clean.contains(ref.split("-")[0]) || ref.contains(clean.split("-")[0])) {
                return i;
            }
        }
        // Try exact match
        for (int i = 0; i < creneaux.length; i++) {
            if (libelle.contains(creneaux[i].split(" - ")[0]) ||
                libelle.contains(creneaux[i].split(" - ")[1])) {
                return i;
            }
        }
        return -1;
    }

    static class TimetableCellRenderer extends DefaultTableCellRenderer {
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
            setHorizontalAlignment(SwingConstants.CENTER);
            setVerticalAlignment(SwingConstants.CENTER);
            
         
            setForeground(Color.BLACK);
            
            if (column == 0) {
                c.setBackground(new Color(200, 220, 240));
                setFont(new Font("Arial", Font.BOLD, 13));
            } else {
                if (value != null && !value.toString().isEmpty()) {
                    c.setBackground(new Color(230, 245, 255));
                } else {
                    c.setBackground(Color.WHITE);
                }
                setFont(new Font("Arial", Font.PLAIN, 11));
            }
            setBorder(BorderFactory.createLineBorder(Color.GRAY));
            return c;
        }
    }
}

