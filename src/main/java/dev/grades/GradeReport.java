package dev.grades;

import java.util.IntSummaryStatistics;
import java.util.Locale;

public final class GradeReport {
    private GradeReport() {}

    public static void main(String[] args) {
        if (args.length == 1 && "--help".equals(args[0])) {
            System.out.println("Usage: java -jar grade-report-1.0.0.jar [scores from 0 to 100]");
            return;
        }
        if (args.length == 0) {
            args = new String[]{"82", "95", "78", "89"};
            System.out.println("Sample scores: " + String.join(" ", args));
        }
        try {
            System.out.println(summarize(args));
        } catch (IllegalArgumentException ex) {
            System.err.println(ex.getMessage());
            System.exit(1);
        }
    }

    static String summarize(String... scores) {
        if (scores.length == 0) {
            throw new IllegalArgumentException("Enter at least one score.");
        }
        IntSummaryStatistics stats = new IntSummaryStatistics();
        for (String score : scores) {
            int value;
            try {
                value = Integer.parseInt(score);
            } catch (NumberFormatException ex) {
                throw new IllegalArgumentException("Expected a whole number, got: " + score);
            }
            if (value < 0 || value > 100) {
                throw new IllegalArgumentException("Score outside 0 to 100: " + score);
            }
            stats.accept(value);
        }
        return String.format(Locale.ROOT,
                "Scores: %d%nAverage: %.2f%nLowest: %d%nHighest: %d%nGrade: %s",
                stats.getCount(), stats.getAverage(), stats.getMin(), stats.getMax(),
                letterGrade(stats.getAverage()));
    }

    static String letterGrade(double average) {
        if (average >= 90) return "A";
        if (average >= 80) return "B";
        if (average >= 70) return "C";
        if (average >= 60) return "D";
        return "F";
    }
}
