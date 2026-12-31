/**
 * Provides methods to calculate and print student score reports.
 */
public class ReportUtil {

    /**
     * Calculates the average of an array of scores.
     *
     * @param scores the array of student scores
     * @return the average score
     */
    public static double calculateAverage(int[] scores) {
        int total = 0;

        for (int score : scores) {
            total += score;
        }

        return (double) total / scores.length;
    }

    /**
     * Prints a report containing the average score.
     *
     * @param scores the array of student scores
     */
    public static void printReport(int[] scores) {
        System.out.println("Average: " + calculateAverage(scores));
    }

    /**
     * Main method to execute the report.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        int[] studentScores = {78, 92, 55, 88};
        printReport(studentScores);
    }
}
