import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class InvoiceApp extends JFrame {
    private Invoice invoice;
    private JTextField txtProductName, txtQuantity, txtUnitPrice;
    private JTextArea txtInvoiceDisplay;

    public InvoiceApp() {
        invoice = new Invoice();

        setTitle("Don Madden’s Invoice Application");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // ===== Input Panel =====
        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 5, 5));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add Line Item"));

        inputPanel.add(new JLabel("Product Name:"));
        txtProductName = new JTextField();
        inputPanel.add(txtProductName);

        inputPanel.add(new JLabel("Quantity:"));
        txtQuantity = new JTextField();
        inputPanel.add(txtQuantity);

        inputPanel.add(new JLabel("Unit Price:"));
        txtUnitPrice = new JTextField();
        inputPanel.add(txtUnitPrice);

        add(inputPanel, BorderLayout.NORTH);

        // ===== Buttons =====
        JPanel buttonPanel = new JPanel();
        JButton btnAdd = new JButton("Add Item");
        JButton btnShow = new JButton("Show Invoice");
        buttonPanel.add(btnAdd);
        buttonPanel.add(btnShow);
        add(buttonPanel, BorderLayout.CENTER);

        // ===== Output Text Area =====
        txtInvoiceDisplay = new JTextArea(15, 40);
        txtInvoiceDisplay.setEditable(false);
        txtInvoiceDisplay.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(txtInvoiceDisplay);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Invoice Output"));
        add(scrollPane, BorderLayout.SOUTH);

        // ===== Add Item Button =====
        btnAdd.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    String name = txtProductName.getText().trim();
                    int qty = Integer.parseInt(txtQuantity.getText().trim());
                    double price = Double.parseDouble(txtUnitPrice.getText().trim());

                    if (name.isEmpty() || qty <= 0 || price < 0) {
                        throw new IllegalArgumentException();
                    }

                    Product product = new Product(name, price);
                    LineItem item = new LineItem(product, qty);
                    invoice.addLineItem(item);

                    JOptionPane.showMessageDialog(null, "Item added successfully!");
                    txtProductName.setText("");
                    txtQuantity.setText("");
                    txtUnitPrice.setText("");
                    txtProductName.requestFocus();

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null,
                            "Invalid input. Please enter a valid product, quantity, and price.",
                            "Input Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // ===== Show Invoice Button =====
        btnShow.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (invoice == null) {
                    txtInvoiceDisplay.setText("No invoice data available.");
                } else if (invoice.getTotalAmountDue() == 0) {
                    txtInvoiceDisplay.setText("No items have been added yet.");
                } else {
                    txtInvoiceDisplay.setText(invoice.getFormattedInvoice());
                }
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            InvoiceApp app = new InvoiceApp();
            app.setVisible(true);
        });
    }
}
