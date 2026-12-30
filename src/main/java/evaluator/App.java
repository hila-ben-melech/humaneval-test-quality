package evaluator;

import java.nio.file.Path;
import java.util.List;

/** Entry point of the evaluation tool. */
public class App {

    public static void main(String[] args) throws Exception {
        Path file = Path.of("data", "humaneval_java.jsonl.gz");
        List<String> taskIds = List.of("Java/5", "Java/46", "Java/114");

        List<Problem> problems = ProblemLoader.load(file, taskIds);
        System.out.println("Loaded " + problems.size() + " problems");
    }
}