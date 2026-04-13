import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ProductManager manager = new ProductManager();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n********************PRODUCT MANAGEMENT****************");
            System.out.println("1. Danh sách sản phẩm");
            System.out.println("2. Thêm mới sản phẩm");
            System.out.println("3. Cập nhật sản phẩm");
            System.out.println("4. Xóa sản phẩm");
            System.out.println("5. Tìm kiếm sản phẩm theo tên");
            System.out.println("6. Thống kê số lượng theo danh mục");
            System.out.println("7. Kiểm tra danh mục tồn tại");
            System.out.println("8. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            int choice = Integer.parseInt(sc.nextLine());

            try {
                switch (choice) {
                    case 1:
                        manager.product_list();
                        break;
                    case 2:
                        System.out.print("Tên sản phẩm: "); String name = sc.nextLine();
                        System.out.print("Giá: "); float price = Float.parseFloat(sc.nextLine());
                        System.out.print("Tiêu đề: "); String title = sc.nextLine();
                        System.out.print("Danh mục: "); String catalog = sc.nextLine();
                        Product pNew = new Product(name, price, title, LocalDate.now(), catalog, true);
                        manager.add_product(pNew);
                        break;
                    case 3:
                        System.out.print("ID sản phẩm cần sửa: "); int idUpdate = Integer.parseInt(sc.nextLine());
                        System.out.print("Tên mới: "); String nameUp = sc.nextLine();
                        System.out.print("Giá mới: "); float priceUp = Float.parseFloat(sc.nextLine());
                        System.out.print("Tiêu đề mới: "); String titleUp = sc.nextLine();
                        System.out.print("Danh mục mới: "); String catalogUp = sc.nextLine();
                        System.out.print("Trạng thái (true/false): "); boolean statusUp = Boolean.parseBoolean(sc.nextLine());
                        Product pUp = new Product(nameUp, priceUp, titleUp, LocalDate.now(), catalogUp, statusUp);
                        pUp.setId(idUpdate);
                        manager.update_product(pUp);
                        break;
                    case 4:
                        System.out.print("Nhập ID cần xóa: "); int idDel = Integer.parseInt(sc.nextLine());
                        manager.delete_product(idDel);
                        break;
                    case 5:
                        System.out.print("Nhập tên sản phẩm: "); String sName = sc.nextLine();
                        manager.info_product_by_name(sName);
                        break;
                    case 6:
                        manager.count_catalog();
                        break;
                    case 7:
                        System.out.print("Nhập tên danh mục: "); String catCheck = sc.nextLine();
                        manager.is_catalog_exists(catCheck);
                        break;
                    case 8:
                        System.out.println("Tạm biệt!");
                        System.exit(0);
                }
            } catch (Exception e) {
                System.out.println("Lỗi: " + e.getMessage());
            }
        }
    }
}