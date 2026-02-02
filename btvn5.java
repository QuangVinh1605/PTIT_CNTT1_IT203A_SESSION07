package Session7;

public class btvn5 {

    static class Config {
        public static final double MAX_SCORE = 10.0;
        public static final double MIN_SCORE = 0.0;

        private Config() {}
    }

    static class ScoreChecker {
        public static boolean isValidScore(double score) {
            return score >= Config.MIN_SCORE && score <= Config.MAX_SCORE;
        }
    }

    public static void main(String[] args) {
        double[] scores = {9.5, -1.0, 10.0, 12.0, 4.25};

        for (double s : scores) {
            System.out.println("Điểm " + s + " hợp lệ? " + ScoreChecker.isValidScore(s));
        }

    }
}
