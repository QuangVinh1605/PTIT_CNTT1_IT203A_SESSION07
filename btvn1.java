package Session7;

public class btvn1 {

    static class Student {
        private String maSV;
        private String tenSV;

        private static int totalStudent = 0;

        public Student(String maSV, String tenSV) {
            this.maSV = maSV;
            this.tenSV = tenSV;
            totalStudent++;
        }

        public void hienThiThongTin() {
            System.out.println("Mã SV: " + maSV + " | Tên SV: " + tenSV);
        }

        public static void hienThiTongSoSinhVien() {
            System.out.println("Tổng số sinh viên đã tạo: " + totalStudent);
        }
    }

    public static void main(String[] args) {
        Student sv1 = new Student("SV001", "Nguyễn Văn A");
        Student sv2 = new Student("SV002", "Trần Thị B");
        Student sv3 = new Student("SV003", "Lê Văn C");

        sv1.hienThiThongTin();
        sv2.hienThiThongTin();
        sv3.hienThiThongTin();

        Student.hienThiTongSoSinhVien();
    }
}
