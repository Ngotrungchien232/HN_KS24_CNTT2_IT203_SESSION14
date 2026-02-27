import java.util.LinkedHashSet;
import java.util.Set;

public class Ex01 {
    public static void main(String[] args) {
        // Dùng LinkedHashSet để vừa không trùng, vừa giữ đúng thứ tự ai đến trước
        Set<String> danhSachKham = new LinkedHashSet<>();

        // Giả sử nhân viên nhập tên bệnh nhân vào hệ thống
        danhSachKham.add("Nguyễn Văn A – Yên Bái");
        danhSachKham.add("Trần Thị B – Thái Bình");
        danhSachKham.add("Nguyễn Văn A – Yên Bái"); // Người này nhập trùng, hệ thống sẽ lờ đi
        danhSachKham.add("Lê Văn C – Hưng Yên");

        // In danh sách gọi khám
        System.out.println("Danh sách gọi khám chính thức:");
        for (String benhNhan : danhSachKham) {
            System.out.println("- " + benhNhan);
        }
    }
}