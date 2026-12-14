import java.sql.*;
import java.util.*;

// DAO semua kode SQL 
public class StudentDAO {
    public List<Student> getAll() throws SQLException {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT nim, name, age FROM students ORDER BY nim";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Student(rs.getString("nim"), rs.getString("name"), rs.getInt("age")));
            }
        }
        return list;
    }

    // CREATE
    public void insert(String nim, String name, int age) throws SQLException {
        execute("INSERT INTO students(nim, name, age) VALUES (?, ?, ?)", nim, name, age);
    }

    // UPDATE: oldNim = NIM lama (untuk mencari baris), newNim = NIM baru
    public void update(String oldNim, String newNim, String name, int age) throws SQLException {
        execute("UPDATE students SET nim=?, name=?, age=? WHERE nim=?", newNim, name, age, oldNim);
    }

    // DELETE
    public void delete(String nim) throws SQLException {
        execute("DELETE FROM students WHERE nim=?", nim);
    }

    // Menjalankan INSERT/UPDATE/DELETE dengan PreparedStatement + TRANSACTION
    private void execute(String sql, Object... params) throws SQLException {
        try (Connection c = DBUtil.getConnection()) {
            c.setAutoCommit(false);                 // mulai transaction
            try (PreparedStatement ps = c.prepareStatement(sql)) {
                for (int i = 0; i < params.length; i++) {
                    ps.setObject(i + 1, params[i]);
                }
                ps.executeUpdate();
                c.commit();  // sukses -> simpan
            } catch (SQLException e) {
                c.rollback(); // gagal -> batalkan
                throw e;
            }
        }
    }
}