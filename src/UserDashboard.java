import javax.swing.*;

public class UserDashboard extends JFrame {

    public UserDashboard(String user) {
        setTitle("User Dashboard");
        setSize(400,300);

        JLabel label = new JLabel("Welcome " + user);
        JButton menuBtn = new JButton("View Menu");
        JButton orderBtn = new JButton("Place Order");

        JPanel panel = new JPanel();
        panel.add(label);
        panel.add(menuBtn);
        panel.add(orderBtn);

        add(panel);
        setVisible(true);
    }
}
