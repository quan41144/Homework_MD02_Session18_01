import java.sql.*;
import java.time.LocalDate;

public class ProductManager {
    private final String url = "jdbc:postgresql://localhost:5432/hwss1801";
    private final String user = "postgres";
    private final String password = "123456";
    private Connection connect() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }
    public void product_list() {
        String sql = "select * from product_list()";
        try (Connection con = connect();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            System.out.println("--- DANH SÁCH SẢN PHẨM ---");
            while (rs.next()) {
                System.out.printf("ID: %d | Tên: %-15s | Giá: %.2f | Tiêu đề: %s | Ngày tạo: %s | Danh mục: %s | Trạng thái: %b\n",
                        rs.getInt("id"), rs.getString("name"), rs.getFloat("price"),
                        rs.getString("title"), rs.getDate("created"),
                        rs.getString("catalog"), rs.getBoolean("status"));
            }
        } catch (SQLException e) {
            System.err.println("Lỗi: " + e.getMessage());
        }
    }
    public void is_catalog_exists(String catalog) {
        String sql = "select * from is_catalog_exists(?)";
        try (Connection conn = connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, catalog);
            ps.execute();
            SQLWarning warning = ps.getWarnings();
            if (warning != null) {
                System.out.println(warning.getMessage());
            } else {
                System.out.println("Đã thực hiện kiểm tra danh mục: " + catalog);
            }
        } catch (SQLException e) {
            System.err.println("Lỗi: " + e.getMessage());
        }
    }
    public void add_product(Product p) {
        String sql = "Select * from add_product(?, ?, ?, ?::date, ?, ?)";
        try (Connection conn = connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getName());
            ps.setFloat(2, p.getPrice());
            ps.setString(3, p.getTitle());
            ps.setDate(4, Date.valueOf(p.getCreated()));
            ps.setString(5, p.getCatalog());
            ps.setBoolean(6, p.getStatus());
            ps.execute();
            System.out.println("Thêm sản phẩm thành công!");
        } catch (SQLException e) {
            System.err.println("Lỗi: " + e.getMessage());
        }
    }
    public void update_product(Product p) {
        String sql = "select * from update_product(?, ?, ?, ?::date, ?, ?)";
        try (Connection conn = connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, p.getId());
            ps.setString(2, p.getName());
            ps.setFloat(3, p.getPrice());
            ps.setString(4, p.getTitle());
            ps.setDate(5, Date.valueOf(p.getCreated()));
            ps.setString(6, p.getCatalog());
            ps.setBoolean(7, p.getStatus());
            ps.execute();
            System.out.println("Cập nhật thành công!");
        } catch (SQLException e) {
            System.err.println("Lỗi: " + e.getMessage());
        }
    }
    public void delete_product(int id) {
        String sql = "select * from delete_product(?)";
        try (Connection conn = connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.execute();
            System.out.println("Xóa thành công ID: " + id);
        } catch (SQLException e) {
            System.err.println("Lỗi: " + e.getMessage());
        }
    }
    public void info_product_by_id(int id) {
        String sql = "select * from info_product_by_id(?)";
        try (Connection conn = connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    System.out.printf("TÌM THẤY -> ID: %d | Tên: %s | Giá: %.2f | Danh mục: %s\n",
                            rs.getInt("id"), rs.getString("name"), rs.getFloat("price"), rs.getString("catalog"));
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi: " + e.getMessage());
        }
    }
    public void info_product_by_name(String name) {
        String sql = "select * from info_product_by_name(?)";
        try (Connection conn = connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            try (ResultSet rs = ps.executeQuery()) {
                boolean found = false;
                while (rs.next()) {
                    found = true;
                    System.out.printf("TÌM THẤY -> ID: %d | Tên: %s | Giá: %.2f | Danh mục: %s\n",
                            rs.getInt("id"), rs.getString("name"), rs.getFloat("price"), rs.getString("catalog"));
                }
                if (!found) System.out.println("Không tìm thấy sản phẩm nào có tên: " + name);
            }
        } catch (SQLException e) {
            System.err.println("Lỗi: " + e.getMessage());
        }
    }
    public void count_catalog() {
        String sql = "select * from count_catalog()";
        try (Connection conn = connect();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            System.out.println("--- THỐNG KÊ DANH MỤC ---");
            while (rs.next()) {
                System.out.printf("Danh mục: %-15s | Số lượng: %d\n",
                        rs.getString("catalog_name"), rs.getLong("total_cnt"));
            }
        } catch (SQLException e) {
            System.err.println("Lỗi: " + e.getMessage());
        }
    }
}