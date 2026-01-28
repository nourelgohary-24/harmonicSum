public class HarmonicSum {
    public static void harmonicSum() {
        int n = 50000;

        double sumLeftToRight = 0.0;
        double sumRightToLeft = 0.0;

        // Left to Right
        for (int i = 1; i <= n; i++) {
            sumLeftToRight += 1.0 / i;
        }
        // Right to Left
        for (int i = n; i >= 1; i--) {
            sumRightToLeft += 1.0 / i;
        }
        double difference = sumRightToLeft - sumLeftToRight;

        System.out.println("Left to Right Sum: " + sumLeftToRight);
        System.out.println("Right to Left Sum: " + sumRightToLeft);
        System.out.println("Difference:     " + difference);
        }

        public static void main(String[] args) {
            harmonicSum();
        }
    }