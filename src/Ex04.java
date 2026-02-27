import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class Ex04 {
    public static void main(String[] args) {
        // Danh sách các ca bệnh báo cáo
        List<String> danhSachCaBenh = Arrays.asList(
                "Cúm A", "Sốt xuất huyết", "Cúm A", "Covid-19", "Cúm A", "Sốt xuất huyết"
        );

        // Dùng TreeMap để tự động sắp xếp key theo thứ tự A-Z
        Map<String, Integer> thongKe = new TreeMap<>();

        for (String benh : danhSachCaBenh) {
            // Kiểm tra: Nếu bệnh đã có trong Map thì lấy số cũ + 1
            if (thongKe.containsKey(benh)) {
                int soCaHienTai = thongKe.get(benh);
                thongKe.put(benh, soCaHienTai + 1);
            } else {
                // Nếu chưa có, đặt là 1 ca đầu tiên
                thongKe.put(benh, 1);
            }
        }

        // In báo cáo (Kết quả sẽ tự động được sắp xếp theo tên bệnh)
        System.out.println("BÁO CÁO DỊCH TỄ HÀNG NGÀY:");
        for (String tenBenh : thongKe.keySet()) {
            System.out.println(tenBenh + ": " + thongKe.get(tenBenh) + " ca");
        }
    }
}