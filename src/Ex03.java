import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Ex03 {
    public static void main(String[] args) {
        // 1. Tạo danh sách thành phần trong thuốc
        Set<String> thanhPhanThuoc = new HashSet<>(Arrays.asList("Aspirin", "Caffeine", "Paracetamol"));

        // 2. Tạo danh sách chất bệnh nhân bị dị ứng
        Set<String> chatDiUng = new HashSet<>(Arrays.asList("Penicillin", "Aspirin", "Pollen"));

        // Tìm CẢNH BÁO DỊ ỨNG (Giao của 2 tập hợp)
        // Chúng ta tạo một bản sao để không làm hỏng dữ liệu gốc
        Set<String> canhBao = new HashSet<>(thanhPhanThuoc);
        // Chỉ giữ lại những chất có trong danh sách dị ứng
        canhBao.retainAll(chatDiUng);


        // Tìm THÀNH PHẦN AN TOÀN (Hiệu của 2 tập hợp)
        Set<String> anToan = new HashSet<>(thanhPhanThuoc);
        // xóa hết những chất mà bệnh nhân dị ứng
        anToan.removeAll(chatDiUng);

        // In kết quả
        System.out.println("Thuốc gồm: " + thanhPhanThuoc);
        System.out.println("Bệnh nhân dị ứng: " + chatDiUng);
        System.out.println("---------------------------------");
        System.out.println("Cảnh báo dị ứng: " + canhBao);
        System.out.println("Thành phần an toàn: " + anToan);
    }
}