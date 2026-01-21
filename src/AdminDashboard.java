import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class AdminDashboard extends JFrame {
    private JTable orderTable;
    private DefaultTableModel tableModel;

    public AdminDashboard() {
        setTitle("Admin Dashboard - Order History");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // --- 1. Header Banner ---
        try {
            ImageIcon icon = new ImageIcon(getClass().getResource("/images/cafebar.png"));
            Image img = icon.getImage().getScaledInstance(900, 150, Image.SCALE_SMOOTH);
            add(new JLabel(new ImageIcon(img)), BorderLayout.NORTH);
        } catch (Exception e) {}

        // --- 2. Center: Orders Table ---
        String[] columns = {"ID", "Ordered Items", "Total Amount"};
        tableModel = new DefaultTableModel(columns, 0);
        orderTable = new JTable(tableModel);
        
        // Table styling for professional look
        orderTable.setRowHeight(30);
        orderTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        
        JScrollPane scrollPane = new JScrollPane(orderTable);
        add(scrollPane, BorderLayout.CENTER);

        // --- 3. Bottom: Controls ---
        JPanel bottomPanel = new JPanel();
        JButton btnRefresh = new JButton("REFRESH DATA");
        JButton btnClose = new JButton("CLOSE");

        btnRefresh.setBackground(new Color(34, 139, 34));
        btnRefresh.setForeground(Color.WHITE);
        
        btnRefresh.addActionListener(e -> fetchOrders());
        btnClose.addActionListener(e -> dispose());

        bottomPanel.add(btnRefresh);

        JButton btnManageMenu = new JButton("MANAGE MENU");
        btnManageMenu.setBackground(new Color(70, 130, 180));
        btnManageMenu.setForeground(Color.WHITE);
        btnManageMenu.addActionListener(e -> {
            new AdminMenuFrame().setVisible(true);
            dispose();
        });
        bottomPanel.add(btnManageMenu);

        JButton btnLogout = new JButton("LOG OUT");
        btnLogout.setBackground(new Color(220, 20, 60));
        btnLogout.setForeground(Color.WHITE);
        btnLogout.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });
        bottomPanel.add(btnLogout);

        bottomPanel.add(btnClose);
        add(bottomPanel, BorderLayout.SOUTH);

        // Auto-load data when window opens
        fetchOrders();
    }

    private void fetchOrders() {
        tableModel.setRowCount(0); // Clear existing data
        Connection con = DBConnection.getConnection();
        
        if (con == null) {
            JOptionPane.showMessageDialog(this, "Database connection failed! Please check XAMPP.");
            return;
        }

        try {
            String query = "SELECT * FROM orders ORDER BY order_id ASC";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {
                tableModel.addRow(new Object[]{
                    rs.getInt("order_id"),
                    rs.getString("item_names"),
                    "Rs. " + rs.getDouble("total_amount")
                });
            }
            con.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error fetching orders: " + e.getMessage());
        }
    }
}