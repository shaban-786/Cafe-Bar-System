import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import java.util.HashMap;

public class MenuFrame extends JFrame {
    private DefaultTableModel cartModel;
    private JLabel lblTotal;
    private double totalBill = 0.0;
    private HashMap<String, Double> prices = new HashMap<>();

    public MenuFrame() {
        setTitle("Cafe Management System - Menu & Billing");
        setSize(1200, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // --- Banner & Log Out ---
        JPanel topPanel = new JPanel(new BorderLayout());
        try {
            ImageIcon icon = new ImageIcon(getClass().getResource("/images/cafebar.png"));
            Image img = icon.getImage().getScaledInstance(1200, 200, Image.SCALE_SMOOTH);
            topPanel.add(new JLabel(new ImageIcon(img)), BorderLayout.CENTER);
        } catch (Exception e) {}

        JButton btnLogout = new JButton("LOG OUT");
        btnLogout.setBackground(new Color(220, 20, 60));
        btnLogout.setForeground(Color.WHITE);
        btnLogout.setPreferredSize(new Dimension(100, 40));
        btnLogout.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });
        topPanel.add(btnLogout, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);

        // --- Menu Items (Center) ---
        JPanel menuPanel = new JPanel(new GridLayout(0, 3, 20, 20));
        menuPanel.setBackground(new Color(245, 245, 220));

        // Fetch Items from Database
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM items")) {
            
            // 1. Add Default Items (Old Menu)
            prices.put("Coffee", 150.0);
            prices.put("Tea", 80.0);
            prices.put("Pastry", 120.0);
            prices.put("Sandwich", 200.0);
            prices.put("Cake", 500.0);
            prices.put("Juice", 150.0);

            // 2. Add New Items from Database
            while (rs.next()) {
                String name = rs.getString("name");
                double price = rs.getDouble("price");
                prices.put(name, price);
            }

            // 3. Create Buttons for ALL items
            for (String name : prices.keySet()) {
                JButton btn = createMenuButton(name);
                menuPanel.add(btn);
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading menu: " + e.getMessage());
        }

        add(new JScrollPane(menuPanel), BorderLayout.CENTER);

        // --- Cart Panel (Right) ---
        JPanel cartPanel = new JPanel(new BorderLayout());
        cartPanel.setPreferredSize(new Dimension(350, 0));
        
        cartModel = new DefaultTableModel(new String[]{"Item", "Price"}, 0);
        JTable cartTable = new JTable(cartModel);
        cartPanel.add(new JScrollPane(cartTable), BorderLayout.CENTER);

        // --- Bottom Controls ---
        JPanel bottomPanel = new JPanel(new GridLayout(3, 1, 5, 5));
        
        lblTotal = new JLabel("Total Bill: Rs. 0.0", SwingConstants.CENTER);
        lblTotal.setFont(new Font("Arial", Font.BOLD, 20));

        // NEW: Remove Item Button
        JButton btnRemove = new JButton("REMOVE SELECTED ITEM");
        btnRemove.setBackground(new Color(220, 20, 60)); // Crimson Red
        btnRemove.setForeground(Color.WHITE);
        
        btnRemove.addActionListener(e -> {
            int selectedRow = cartTable.getSelectedRow();
            if (selectedRow != -1) {
                // Get price of the item being removed
                double priceToRemove = (double) cartModel.getValueAt(selectedRow, 1);
                // Subtract from total
                totalBill -= priceToRemove;
                // Remove row from table
                cartModel.removeRow(selectedRow);
                // Update label
                lblTotal.setText("Total Bill: Rs. " + totalBill);
            } else {
                JOptionPane.showMessageDialog(this, "Please select an item from the cart to remove.");
            }
        });

        JButton btnOrder = new JButton("PLACE ORDER");
        btnOrder.setBackground(new Color(34, 139, 34));
        btnOrder.setForeground(Color.WHITE);
        btnOrder.addActionListener(e -> placeOrderAction());

        bottomPanel.add(lblTotal);
        bottomPanel.add(btnRemove);
        bottomPanel.add(btnOrder);
        
        cartPanel.add(bottomPanel, BorderLayout.SOUTH);
        add(cartPanel, BorderLayout.EAST);
    }

    private JButton createMenuButton(String name) {
        JButton btn = new JButton("<html><center><b>" + name + "</b><br>Rs. " + prices.get(name) + "</center></html>");
        btn.setBackground(new Color(139, 69, 19));
        btn.setForeground(Color.WHITE);
        btn.addActionListener(e -> {
            cartModel.addRow(new Object[]{name, prices.get(name)});
            totalBill += prices.get(name);
            lblTotal.setText("Total Bill: Rs. " + totalBill);
        });
        return btn;
    }

    private void placeOrderAction() {
        if (totalBill > 0) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < cartModel.getRowCount(); i++) {
                sb.append(cartModel.getValueAt(i, 0)).append(", ");
            }
            dispose();
            new OrderSuccessFrame(sb.toString(), totalBill).setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, "Your cart is empty!");
        }
    }
}