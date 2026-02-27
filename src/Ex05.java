import java.util.TreeSet;
import java.util.Comparator;

//  Tạo lớp Bệnh nhân (Patient)
class Patient {
    String name;
    int severity; // 1: Nguy kịch, 2: Nặng, 3: Nhẹ
    int arrivalTime; // Giả sử dùng số nguyên như 800 (8:00), 815 (8:15) để dễ so sánh

    public Patient(String name, int severity, int arrivalTime) {
        this.name = name;
        this.severity = severity;
        this.arrivalTime = arrivalTime;
    }


    @Override
    public String toString() {
        return "Bệnh nhân " + name + " (Mức " + severity + ", đến lúc " + arrivalTime + ")";
    }
}

public class Ex05 {
    public static void main(String[] args) {

        //  Tạo TreeSet với bộ so sánh (Comparator) tự định nghĩa
        TreeSet<Patient> hangDoiCapCuu = new TreeSet<>(new Comparator<Patient>() {
            @Override
            public int compare(Patient p1, Patient p2) {
                //  So sánh độ nghiêm trọng (Severity)
                if (p1.severity != p2.severity) {
                    return p1.severity - p2.severity; // Số nhỏ hơn xếp trước
                }
                // Nếu severity bằng nhau, so sánh thời gian đến (ArrivalTime)
                return p1.arrivalTime - p2.arrivalTime; // Ai đến sớm hơn xếp trước
            }
        });

        // Thêm dữ liệu vào hệ thống
        hangDoiCapCuu.add(new Patient("A", 3, 800));
        hangDoiCapCuu.add(new Patient("B", 1, 815));
        hangDoiCapCuu.add(new Patient("C", 1, 805));

        //  In kết quả thứ tự xử lý
        System.out.println("THỨ TỰ ƯU TIÊN CẤP CỨU:");
        for (Patient p : hangDoiCapCuu) {
            System.out.println(p);
        }
    }
}