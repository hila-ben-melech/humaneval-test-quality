package evaluator;

import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/** Measures how many PIT mutants the original tests detect. */
public class MutationCheck implements Check {

    private final ProjectGenerator generator;

    public MutationCheck(ProjectGenerator generator) {
        this.generator = generator;
    }

    @Override
    public String name() {
        return "mutation";
    }

    @Override
    public List<Map<String, String>> run(Problem problem) throws Exception {
        Path project = generator.generate(problem);
        boolean ok = MavenRunner.run(project,
                "test-compile", "org.pitest:pitest-maven:mutationCoverage");

        // LinkedHashMap keeps the columns in the order they were added.
        Map<String, String> row = new LinkedHashMap<>();
        row.put("task_id", problem.taskId());

        if (ok) {
            PitReport report = PitReport.read(
                    project.resolve("target/pit-reports/mutations.xml"));
            double score = 100.0 * report.killed() / report.total();
            row.put("killed", String.valueOf(report.killed()));
            row.put("total", String.valueOf(report.total()));
            row.put("score", String.format(Locale.ROOT, "%.1f", score));
            row.put("status", "OK");
        } else {
            // Leave the numbers empty so a failed run is not read as a score of 0.
            row.put("killed", "");
            row.put("total", "");
            row.put("score", "");
            row.put("status", "ERROR");
        }
        return List.of(row);
    }
}