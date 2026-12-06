import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GradeAnalyzerTest {
    @TempDir
    Path tempDir;

    @Test
    void readScoresKeepsValidScoresAndSkipsInvalidEntries() throws Exception {
        Path inputFile = tempDir.resolve("scores.txt");
        Files.writeString(inputFile, "95\ninvalid\n-1\n101\n\n80\n");

        ArrayList<Integer> scores = GradeAnalyzer.readScores(inputFile.toString());

        assertEquals(List.of(95, 80), scores);
    }

    @Test
    void calculateAverageReturnsMeanOfScores() {
        ArrayList<Integer> scores = new ArrayList<>(List.of(70, 80, 90));

        assertEquals(80.0, GradeAnalyzer.calculateAverage(scores));
    }

    @Test
    void calculateAverageReturnsExactMeanForTenScores() {
        ArrayList<Integer> scores = new ArrayList<>(List.of(
                100, 95, 90, 85, 80, 75, 70, 65, 60, 55));

        assertEquals(77.5, GradeAnalyzer.calculateAverage(scores));
    }

    @Test
    void calculateAverageReturnsZeroForEmptyScores() {
        assertEquals(0.0, GradeAnalyzer.calculateAverage(new ArrayList<>()));
    }

    @Test
    void writeReportWritesStatisticsAndInvalidLineCount() throws Exception {
        Path inputFile = tempDir.resolve("input.txt");
        Path reportFile = tempDir.resolve("report.txt");
        Files.writeString(inputFile, "75\nnot-a-score\n");
        ArrayList<Integer> scores = GradeAnalyzer.readScores(inputFile.toString());

        GradeAnalyzer.writeReport(scores, 75.0, 75, 75, reportFile.toString());
        String report = Files.readString(reportFile);

        assertTrue(report.contains("Total Scores Processed: 1"));
        assertTrue(report.contains("Invalid Lines Skipped: 1"));
        assertTrue(report.contains("Average score: 75.0"));
        assertTrue(report.contains("Highest score: 75"));
        assertTrue(report.contains("Lowest score: 75"));
    }

    @Test
    void countGradeBandsPrintsCountsForEveryBand() {
        ArrayList<Integer> scores = new ArrayList<>(List.of(95, 85, 75, 65, 55));
        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        try {
            System.setOut(new PrintStream(output));
            GradeAnalyzer.countGradeBands(scores);
        } finally {
            System.setOut(originalOut);
        }

        String result = output.toString();
        assertTrue(result.contains("A (90-100):   1"));
        assertTrue(result.contains("B (80-89):    1"));
        assertTrue(result.contains("C (70-79):    1"));
        assertTrue(result.contains("D (60-69):    1"));
        assertTrue(result.contains("F (below 60): 1"));
    }
}