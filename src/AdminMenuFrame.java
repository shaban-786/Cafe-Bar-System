import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class AdminMenuFrame extends JFrame {
    private JTable itemTable;
    private DefaultTableModel tableModel;
    private JTextField txtName, txtPrice;

    public AdminMenuFrame() {
        setTitle("Admin - Manage Cafe Menu");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // --- 1. Top Banner ---
        try {
            ImageIcon icon = new ImageIcon(getClass().getResource("/images/cafebar.png"));
            Image img = icon.getImage().getScaledInstance(1000, 150, Image.SCALE_SMOOTH);
            add(new JLabel(new ImageIcon(img)), BorderLayout.NORTH);
        } catch (Exception e) {}

        // --- 2. Left Panel (Controls) ---
        JPanel controlPanel = new JPanel(null);
        controlPanel.setPreferredSize(new Dimension(300, 0));
        controlPanel.setBackground(new Color(45, 45, 45));

        JLabel lbl1 = new JLabel("Item Name:"); lbl1.setForeground(Color.WHITE);
        lbl1.setBounds(20, 30, 100, 25); controlPanel.add(lbl1);
        
        txtName = new JTextField(); txtName.setBounds(20, 60, 250, 30);
        controlPanel.add(txtName);

        JLabel lbl2 = new JLabel("Price:"); lbl2.setForeground(Color.WHITE);
        lbl2.setBounds(20, 110, 100, 25); controlPanel.add(lbl2);
        
        txtPrice = new JTextField(); txtPrice.setBounds(20, 140, 250, 30);
        controlPanel.add(txtPrice);

        JButton btnAdd = new JButton("ADD ITEM");
        btnAdd.setBackground(new Color(34, 139, 34)); btnAdd.setForeground(Color.WHITE);
        btnAdd.setBounds(20, 210, 250, 40); controlPanel.add(btnAdd);

        JButton btnDelete = new JButton("REMOVE SELECTED");
        btnDelete.setBackground(new Color(178, 34, 34)); btnDelete.setForeground(Color.WHITE);
        btnDelete.setBounds(20, 270, 250, 40); controlPanel.add(btnDelete);

        JButton btnBack = new JButton("BACK TO DASHBOARD");
        btnBack.setBackground(new Color(70, 130, 180)); btnBack.setForeground(Color.WHITE);
        btnBack.setBounds(20, 330, 250, 40); 
        btnBack.addActionListener(e -> {
            new AdminDashboard().setVisible(true);
            dispose();
        });
        controlPanel.add(btnBack);

        add(controlPanel, BorderLayout.WEST);

        // --- 3. Right Panel (Table) ---
        String[] columns = {"ID", "Item Name", "Price"};
        tableModel = new DefaultTableModel(columns, 0);
        itemTable = new JTable(tableModel);
        add(new JScrollPane(itemTable), BorderLayout.CENTER);

        // --- Database Actions ---
        loadData(); // App khulte hi data dikhaye

        btnAdd.addActionListener(e -> {
            try (Connection con = DBConnection.getConnection()) {
                String sql = "INSERT INTO items (name, price) VALUES (?, ?)";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setString(1, txtName.getText());
                pst.setString(2, txtPrice.getText());
                pst.executeUpdate();
                loadData(); // Refresh table
                txtName.setText(""); txtPrice.setText("");
            } catch (Exception ex) { ex.printStackTrace(); }
        });

        btnDelete.addActionListener(e -> {
            int row = itemTable.getSelectedRow();
            if (row != -1) {
                String id = tableModel.getValueAt(row, 0).toString();
                try (Connection con = DBConnection.getConnection()) {
                    PreparedStatement pst = con.prepareStatement("DELETE FROM items WHERE id=?");
                    pst.setString(1, id);
                    pst.executeUpdate();
                    loadData();
                } catch (Exception ex) { ex.printStackTrace(); }
            }
        });
    }

    private void loadData() {
        tableModel.setRowCount(0);
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM items")) {
            while (rs.next()) {
                tableModel.addRow(new Object[]{rs.getInt("id"), rs.getString("name"), rs.getString("price")});
            }
        } catch (Exception e) { e.printStackTrace(); }
    }
}