import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {
    private JTextField userField;
    private JPasswordField passField;

    public LoginFrame() {
        setTitle("Cafe Login");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null); 

        try {
            // Background Image
            ImageIcon icon = new ImageIcon(getClass().getResource("/images/cafebar.png"));
            Image img = icon.getImage().getScaledInstance(800, 500, Image.SCALE_SMOOTH);
            JLabel background = new JLabel(new ImageIcon(img));
            background.setBounds(0, 0, 800, 500);

            // Transparent Login Panel
            JPanel loginPanel = new JPanel(null);
            loginPanel.setBackground(new Color(0, 0, 0, 160)); 
            loginPanel.setBounds(250, 80, 300, 320);

            JLabel title = new JLabel("CAFE LOGIN", SwingConstants.CENTER);
            title.setFont(new Font("Serif", Font.BOLD, 22));
            title.setForeground(Color.WHITE);
            title.setBounds(0, 20, 300, 30);
            loginPanel.add(title);

            JLabel uLbl = new JLabel("Username:"); uLbl.setForeground(Color.WHITE);
            uLbl.setBounds(40, 70, 100, 25); loginPanel.add(uLbl);
            userField = new JTextField(); userField.setBounds(40, 100, 220, 30);
            loginPanel.add(userField);

            JLabel pLbl = new JLabel("Password:"); pLbl.setForeground(Color.WHITE);
            pLbl.setBounds(40, 150, 100, 25); loginPanel.add(pLbl);
            passField = new JPasswordField(); passField.setBounds(40, 180, 220, 30);
            loginPanel.add(passField);

            JButton loginBtn = new JButton("Login");
            loginBtn.setBackground(new Color(139, 69, 19));
            loginBtn.setForeground(Color.WHITE);
            loginBtn.setBounds(40, 240, 220, 35);
            loginPanel.add(loginBtn);

            // Action: Login Validation and Navigation
            loginBtn.addActionListener(e -> {
                String username = userField.getText().trim();
                String password = new String(passField.getPassword()).trim();

                if (username.isEmpty() || password.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Please enter both Username and Password!", "Warning", JOptionPane.WARNING_MESSAGE);
                } else if (username.equals("admin") && password.equals("admin123")) {
                    dispose();
                    new AdminDashboard().setVisible(true);
                } else {
                    dispose();
                    new MenuFrame().setVisible(true);
                }
            });

            add(loginPanel);
            add(background);
            
        } catch (Exception e) {
            System.out.println("Image Error: " + e.getMessage());
        }
    }
}