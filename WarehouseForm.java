import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class WarehouseForm extends JFrame {
    private JPanel mainPanel;
    private JTable tableProducts;
    private JTextField txtName, txtQty, txtPrice, txtId;
    private JButton btnAdd;
    private JLabel lblTotalStatus;

    private ProductDAO dao = new ProductDAO();

    public WarehouseForm() {
        if (mainPanel == null) {
            JOptionPane.showMessageDialog(this, "Błąd: mainPanel nie został powiązany w UI Designerze!");
            return;
        }

        setContentPane(mainPanel);
        setTitle("Magazyn v1.0");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        String[] columns = {"ID", "Nazwa", "Ilość", "Cena", "Wartość"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        tableProducts.setModel(model);

        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int id = Integer.parseInt(txtId.getText());
                    String name = txtName.getText();
                    int qty = Integer.parseInt(txtQty.getText());
                    double price = Double.parseDouble(txtPrice.getText());

                    dao.addProduct(new Product(id, name, qty, price));

                    refreshUI();
                    clearFields();

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Wprowadź poprawne dane liczbowe!");
                }
            }
        });

        pack();
        setLocationRelativeTo(null);
    }

    private void refreshUI() {
        DefaultTableModel model = (DefaultTableModel) tableProducts.getModel();
        model.setRowCount(0);

        for (Product p : dao.getProducts()) {
            model.addRow(new Object[]{
                    p.getId(), p.getName(), p.getQuantity(), p.getPrice(), p.getQuantity() * p.getPrice()
            });
        }

        lblTotalStatus.setText("Łączna wartość magazynu: " + String.format("%.2f", dao.getTotalValue()) + " zł");
    }

    private void clearFields() {
        txtId.setText("");
        txtName.setText("");
        txtQty.setText("");
        txtPrice.setText("");
    }
}
