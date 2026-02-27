import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class Demo_TrenLop {
    public static void main(String[] args) {
        // mảng cố định 100 phần tử
        int[] mangSo = new int[100];
        Random rad = new Random();

        for (int i = 0; i < 100; i++) {
            // lưu số ngẫu nhiên vào mảng 
            mangSo[i] = rad.nextInt(1001);
        }

        System.out.println("Đã khởi tạo mảng 100 số ngẫu nhiên.");

        // --- 1.1 Loại bỏ các phần tử trùng lặp ---
        // Chúng ta duyệt mảng và đẩy từng phần tử vào Set.
        // Set sẽ tự động chỉ giữ lại các giá trị duy nhất.
        Set<Integer> setDuyNhat = new HashSet<>();
        for (int so : mangSo) {
            setDuyNhat.add(so);
        }

        System.out.println("\nCác số duy nhất hiện có (sau khi lọc trùng):");
        System.out.println(setDuyNhat);

        // --- 1.2 Đếm số lần xuất hiện ---
        System.out.println("\nThống kê số lần xuất hiện:");
        for (Integer soDuyNhat : setDuyNhat) {
            int dem = 0;
            // Với mỗi số trong Set, ta chạy một vòng lặp kiểm tra toàn bộ mảng gốc
            for (int soTrongMang : mangSo) {
                if (soDuyNhat == soTrongMang) {
                    dem++;
                }
            }
            System.out.println("Số " + soDuyNhat + " xuất hiện: " + dem + " lần");
        }
    }
}