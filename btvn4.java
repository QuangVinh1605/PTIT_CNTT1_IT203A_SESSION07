package Session7;

public class btvn4 {

    static class ClassRoom {
        private String studentName;
        private static double classFund = 0;

        public ClassRoom(String studentName) {
            this.studentName = studentName;
        }

        public void dongQuy(double amount) {
            if (amount <= 0) {
                System.out.println(studentName + " đóng không hợp lệ: " + amount);
                return;
            }
            classFund += amount;
            System.out.println(studentName + " đã đóng: " + amount + " | Quỹ hiện tại: " + classFund);
        }

        public static void xemTongQuy() {
            System.out.println("Tổng quỹ lớp: " + classFund);
        }
    }

    public static void main(String[] args) {
        ClassRoom sv1 = new ClassRoom("Nguyễn Văn A");
        ClassRoom sv2 = new ClassRoom("Trần Thị B");
        ClassRoom sv3 = new ClassRoom("Lê Văn C");

        sv1.dongQuy(50000);
        sv2.dongQuy(100000);
        sv3.dongQuy(75000);

        ClassRoom.xemTongQuy();

        sv1.dongQuy(25000);
        ClassRoom.xemTongQuy();
    }
}
