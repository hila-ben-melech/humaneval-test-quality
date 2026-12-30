package evaluator;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.GZIPInputStream;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

/** Loads selected problems from the HumanEval-X Java dataset. */
public class ProblemLoader {

    public static List<Problem> load(Path file, List<String> taskIds) throws IOException {
        List<Problem> problems = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(
                        new GZIPInputStream(
                                Files.newInputStream(file)), StandardCharsets.UTF_8))) {

            String line;
            while ((line = reader.readLine()) != null) {
                JsonObject json = JsonParser.parseString(line).getAsJsonObject();
                String taskId = json.get("task_id").getAsString();

                if (taskIds.contains(taskId)) {
                    Problem problem = new Problem(
                            taskId,
                            json.get("prompt").getAsString(),
                            json.get("canonical_solution").getAsString(),
                            json.get("test").getAsString());
                    problems.add(problem);
                }
            }
        }

        if (problems.size() != taskIds.size()) {
            throw new IOException("Expected " + taskIds.size()
                    + " problems but found " + problems.size());
        }
        return problems;
    }
}