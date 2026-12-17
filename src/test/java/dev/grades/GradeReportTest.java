package dev.grades;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class GradeReportTest {
    @Test
    void reportsCountAverageRangeAndGrade() {
        assertEquals(String.join(System.lineSeparator(),
                "Scores: 3", "Average: 80.33", "Lowest: 61", "Highest: 100", "Grade: B"),
                GradeReport.summarize("100", "61", "80"));
    }

    @ParameterizedTest
    @CsvSource({"100,A", "90,A", "89.99,B", "80,B", "79.99,C", "70,C",
            "69.99,D", "60,D", "59.99,F", "0,F"})
    void gradesTheUnroundedAverage(double average, String expected) {
        assertEquals(expected, GradeReport.letterGrade(average));
    }

    @ParameterizedTest
    @ValueSource(strings = {"-1", "101", "7.5", "abc", ""})
    void rejectsInvalidScores(String invalid) {
        assertThrows(IllegalArgumentException.class, () -> GradeReport.summarize("70", invalid));
    }

    @Test
    void requiresAScoreForCalculation() {
        assertThrows(IllegalArgumentException.class, () -> GradeReport.summarize());
    }
}
