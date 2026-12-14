import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

// GUI: tidak ada SQL, memanggil DAO
public class StudentGUI extends JFrame {
    private JTextField tfNim = new JTextField("F1D025", 10);
    private JTextField tfName = new JTextField(10);
    private JTextField tfAge = new JTextField(4);
    private JButton btnAdd = new JButton("Add");
    private JButton btnUpdate = new JButton("Update");
    private JButton btnDelete = new JButton("Delete");
    private JButton btnRefresh = new JButton("Refresh");
    private JLabel lblStatus = new JLabel("Ready");
    private DefaultTableModel model = new DefaultTableModel(new String[]{"NIM", "Name", "Age"}, 0);
    private JTable table = new JTable(model);
    private StudentDAO dao = new StudentDAO();

    // Pekerjaan database yang dijalankan di thread terpisah
    interface DbWork { void run() throws Exception; }

    public StudentGUI() {
        super("Student CRUD - JDBC + Thread");

        JPanel top = new JPanel();
        top.add(new JLabel("NIM:"));
        top.add(tfNim);
        top.add(new JLabel("Name:"));
        top.add(tfName);
        top.add(new JLabel("Age:"));
        top.add(tfAge);

        JPanel bottom = new JPanel();
        bottom.add(btnAdd);
        bottom.add(btnUpdate);
        bottom.add(btnDelete);
        bottom.add(btnRefresh);
        bottom.add(lblStatus);

        add(top, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        //isi kolom NIM, Name, Age
        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                tfNim.setText(model.getValueAt(row, 0).toString());
                tfName.setText(model.getValueAt(row, 1).toString());
                tfAge.setText(model.getValueAt(row, 2).toString());
            }
        });

        btnAdd.addActionListener(e -> addStudent());
        btnUpdate.addActionListener(e -> updateStudent());
        btnDelete.addActionListener(e -> deleteStudent());
        btnRefresh.addActionListener(e -> runInThread("Loading...", () -> { }));

        setSize(650, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        runInThread("Loading...", () -> { });  
    }

    private void runInThread(String message, DbWork work) {
        setButtonsEnabled(false); // 1. disable tombol
        lblStatus.setText(message); // 2. tampilkan label "Saving..."

        new Thread(() -> {  // 3. DB berjalan di thread lain
            List<Student> data = null;
            String result;
            try {
                Thread.sleep(1000); // jeda "Saving..." terlihat
                work.run(); // jalankan INSERT/UPDATE/DELETE
                data = dao.getAll(); // ambil data terbaru
                result = "Done";
            } catch (Exception ex) {
                result = "Error: " + ex.getMessage();
            }

            final List<Student> finalData = data;
            final String finalResult = result;
            SwingUtilities.invokeLater(() -> {
                if (finalData != null) {
                    model.setRowCount(0);
                    for (Student s : finalData) {
                        model.addRow(new Object[]{s.getNim(), s.getName(), s.getAge()});
                    }
                }
                lblStatus.setText(finalResult);
                setButtonsEnabled(true); 
            });
        }).start();
    }

    private void setButtonsEnabled(boolean on) {
        btnAdd.setEnabled(on);
        btnUpdate.setEnabled(on);
        btnDelete.setEnabled(on);
        btnRefresh.setEnabled(on);
    }

    private void addStudent() {
        try {
            String nim = tfNim.getText().trim();
            String name = tfName.getText().trim();
            int age = Integer.parseInt(tfAge.getText().trim());
            if (nim.isEmpty() || name.isEmpty()) throw new NumberFormatException();
            runInThread("Saving...", () -> dao.insert(nim, name, age));
            tfNim.setText("F1D025");
            tfName.setText("");
            tfAge.setText("");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Isi NIM, Name, dan Age (angka) dengan benar");
        }
    }

    private void updateStudent() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Pilih baris yang mau diupdate");
            return;
        }
        try {
            String oldNim = model.getValueAt(row, 0).toString();   // NIM lama (dari tabel)
            String newNim = tfNim.getText().trim();                // NIM baru (dari kotak input)
            String name = tfName.getText().trim();
            int age = Integer.parseInt(tfAge.getText().trim());
            if (newNim.isEmpty() || name.isEmpty()) throw new NumberFormatException();
            runInThread("Saving...", () -> dao.update(oldNim, newNim, name, age));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Isi NIM, Name, dan Age (angka) dengan benar");
        }
    }

    private void deleteStudent() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Pilih baris yang mau dihapus");
            return;
        }
        String nim = model.getValueAt(row, 0).toString();
        runInThread("Deleting...", () -> dao.delete(nim));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StudentGUI().setVisible(true));
    }
}