import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class CartFrame extends JFrame {
    private DefaultListModel<String> model;
    private JList<String> cartList;
    private JLabel totalLabel;
    private ArrayList<MenuItem> cartItems;

    public CartFrame() {
        setTitle("Cart");
        setSize(500, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        setLayout(null);

        // Background
        JLabel background = new JLabel();
        background.setBounds(0,0,500,500);
        ImageIcon bgIcon = new ImageIcon("images/cafe_background.jpg");
        background.setIcon(new ImageIcon(bgIcon.getImage().getScaledInstance(500,500,Image.SCALE_SMOOTH)));
        setContentPane(background);
        background.setLayout(null);

        // Banner
        JLabel banner = new JLabel();
        banner.setBounds(0,0,500,80);
        ImageIcon bannerIcon = new ImageIcon("images/cafe_banner.jpg");
        banner.setIcon(new ImageIcon(bannerIcon.getImage().getScaledInstance(500,80,Image.SCALE_SMOOTH)));
        background.add(banner);

        // Cart List
        model = new DefaultListModel<>();
        cartList = new JList<>(model);
        JScrollPane scroll = new JScrollPane(cartList);
        scroll.setBounds(20, 100, 450, 300);
        background.add(scroll);

        // Total
        totalLabel = new JLabel("Total: Rs.0");
        totalLabel.setBounds(20, 420, 200, 30);
        totalLabel.setFont(new Font("Arial", Font.BOLD, 16));
        totalLabel.setForeground(Color.WHITE);
        background.add(totalLabel);

        cartItems = new ArrayList<>();

        setVisible(false); // Initially hidden
    }

    public void addItem(MenuItem item){
        cartItems.add(item);
        model.addElement(item.getName() + " Rs." + item.getPrice());
        updateTotal();
    }

    public void removeSelectedItem(){
        int index = cartList.getSelectedIndex();
        if(index >=0){
            cartItems.remove(index);
            model.remove(index);
            updateTotal();
        }
    }

    private void updateTotal(){
        int total = 0;
        for(MenuItem m: cartItems) total += m.getPrice();
        totalLabel.setText("Total: Rs." + total);
    }
}
