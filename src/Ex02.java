import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Ex02 {
    public static void main(String[] args) {
        // Tạo Map: Key là mã thuốc, Value là tên thuốc
        Map<String, String> danhMucThuoc = new HashMap<>();

        // Thêm 5 loại thuốc mẫu
        danhMucThuoc.put("T01", "Paracetamol");
        danhMucThuoc.put("T02", "Ibuprofen");
        danhMucThuoc.put("T03", "Amoxicillin");
        danhMucThuoc.put("T04", "Vitamin C");
        danhMucThuoc.put("T05", "Dextromethorphan");

        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập mã thuốc cần tra cứu: ");
        String maThuoc = sc.nextLine();

        // Kiểm tra mã thuốc trong Map
        if (danhMucThuoc.containsKey(maThuoc)) {
            // Nếu có, lấy giá trị ra bằng phương thức get()
            System.out.println("Tên thuốc: " + danhMucThuoc.get(maThuoc));
        } else {
            System.out.println("Thuốc không tồn tại trong danh mục BHYT.");
        }
    }
}