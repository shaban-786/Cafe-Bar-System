import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class OrderSuccessFrame extends JFrame {
    public OrderSuccessFrame(String itemsList, double finalBill) {
        setTitle("Order Confirmed");
        setSize(500, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        
        saveOrder(itemsList, finalBill);

        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        
        JLabel head = new JLabel("ORDER SUCCESSFUL!");
        head.setForeground(new Color(34, 139, 34));
        
        JTextArea area = new JTextArea("Items: " + itemsList + "\nTotal: " + finalBill);
        area.setEditable(false);
        
        JButton btn = new JButton("Return to Menu");
        btn.addActionListener(e -> {
            dispose();
            new MenuFrame().setVisible(true);
        });

        p.add(head); p.add(area); p.add(btn);
        add(p);
    }

    private void saveOrder(String items, double bill) {
        Connection con = DBConnection.getConnection();
        if (con == null) {
            JOptionPane.showMessageDialog(this, "Database Connection Error! Please check XAMPP.");
            return;
        }
        try {
            PreparedStatement pst = con.prepareStatement("INSERT INTO orders (item_names, total_amount) VALUES (?, ?)");
            pst.setString(1, items);
            pst.setDouble(2, bill);
            pst.executeUpdate();
            con.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "SQL Error: " + e.getMessage());
        }
    }
}