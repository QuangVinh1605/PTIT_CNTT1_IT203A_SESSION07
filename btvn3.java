package Session7;

public class btvn3 {

    static class ScoreUtils {
        private ScoreUtils() {}

        public static boolean checkPass(double score) {
            return score >= 5.0;
        }

        public static double calculateAverage(double[] scores) {
            if (scores == null || scores.length == 0) return 0.0;

            double sum = 0.0;
            for (double s : scores) {
                sum += s;
            }
            return sum / scores.length;
        }
    }

    public static void main(String[] args) {
        double[] scores = {6.5, 8.0, 4.5};

        System.out.print("Danh sách điểm: ");
        for (int i = 0; i < scores.length; i++) {
            System.out.print(scores[i]);
            if (i < scores.length - 1) System.out.print(", ");
        }

        System.out.println("\n\n>> Kết quả xử lý:");
        System.out.printf("- Điểm trung bình cả lớp: %.2f%n", ScoreUtils.calculateAverage(scores));

        for (double s : scores) {
            System.out.println("- Điểm " + s + ": " + (ScoreUtils.checkPass(s) ? "Đạt" : "Trượt"));
        }
    }
}
