import java.util.ArrayList;
public class Invoice {
    private ArrayList<LineItem> items;

    public Invoice() {
        items = new ArrayList<>();
    }

    public void addLineItem(LineItem item) {
        items.add(item);
    }

    public double getTotalAmountDue() {
        double total = 0;
        for (LineItem item : items) {
            total += item.getTotal();
        }
        return total;
    }

    public String getFormattedInvoice() {
        StringBuilder sb = new StringBuilder();
        sb.append("====================================\n");
        sb.append("             INVOICE\n");
        sb.append("====================================\n");
        sb.append("Sam's Small Appliances\n");
        sb.append("100 Main Street\n");
        sb.append("Anytown, CA 98765\n");
        sb.append("------------------------------------\n");
        sb.append(String.format("%-15s %5s   %8s   %8s\n", "Item", "Qty", "Price", "Total"));
        sb.append("------------------------------------\n");

        for (LineItem item : items) {
            sb.append(item.toString()).append("\n");
        }

        sb.append("------------------------------------\n");
        sb.append(String.format("AMOUNT DUE: $%.2f\n", getTotalAmountDue()));
        sb.append("====================================\n");
        return sb.toString();
    }
}
