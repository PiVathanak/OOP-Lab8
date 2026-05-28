package Lab8;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
public class P1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		        JFrame frame = new JFrame("Delete a Student");
		        frame.setSize(600, 450);
		        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		        frame.setLayout(new GridLayout(2, 1));
		        frame.setBackground(Color.LIGHT_GRAY);

		        // ── Top Panel ──
		        JPanel topPanel = new JPanel(new GridLayout(3, 1, 5, 5)); // row column hgep vgep
		        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 10)); // top left buttom right

		        JLabel title = new JLabel("Delete a student");
		        title.setFont(new Font("Arial", Font.BOLD, 20));

		        JLabel idLabel = new JLabel("ID");

		        JPanel inputPanel = new JPanel(new GridLayout(1, 2, 10, 0));
		        JTextField idField = new JTextField();
		        JButton deleteBtn = new JButton("Delete");
		        deleteBtn.setBackground(new Color(100, 160, 230));
		        deleteBtn.setForeground(Color.WHITE);

		        inputPanel.add(idField);
		        inputPanel.add(deleteBtn);

		        topPanel.add(title);
		        topPanel.add(idLabel);
		        topPanel.add(inputPanel);

		        // ── Table Panel ──
		        String[] columns = {"ID", "Name"};
		        Object[][] data = {
		            {"e001", "Makara"},
		            {"e002", "Kompheak"},
		            {"e003", "Mina"},
		            {"e004", "Mesa"},
		            {"e005", "Tola"},
		            {"e006", "Vicheka"}
		        };

		        DefaultTableModel tableModel = new DefaultTableModel(data, columns);
		        JTable table = new JTable(tableModel);
		        JScrollPane scrollPane = new JScrollPane(table);

		        // ── Delete Action ──
		        deleteBtn.addActionListener(e -> {
		            String id = idField.getText().trim();
		            boolean found = false;

		            for (int i = 0; i < tableModel.getRowCount(); i++) {
		                if (tableModel.getValueAt(i, 0).equals(id)) {
		                    tableModel.removeRow(i);
		                    found = true;
		                    JOptionPane.showMessageDialog(frame, "Student " + id + " deleted!");
		                    idField.setText("");
		                    break;
		                }
		            }

		            if (!found) {
		                JOptionPane.showMessageDialog(frame, "ID not found!", "Error", JOptionPane.ERROR_MESSAGE);
		            }
		        });

		        frame.add(topPanel);
		        frame.add(scrollPane);
		        frame.setVisible(true);
		    }

}
