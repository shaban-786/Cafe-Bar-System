import java.util.ArrayList;

public class Order {

    private final ArrayList<MenuItem> items = new ArrayList<>();

    public void addItem(MenuItem m) {
        items.add(m);
    }

    public double getTotal() {
        double total = 0;
        for (MenuItem m : items) {
            total += m.getPrice();
        }
        return total;
    }
}
