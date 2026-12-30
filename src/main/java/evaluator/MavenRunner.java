package evaluator;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/** Runs Maven commands on a project, using the wrapper in the repository root. */
public class MavenRunner {

    /** Runs the given goals on a project and returns true if the build succeeded. */
    public static boolean run(Path projectDir, String... goals)
            throws IOException, InterruptedException {
        boolean windows = System.getProperty("os.name").startsWith("Windows");
        String wrapper = windows ? "mvnw.cmd" : "mvnw";

        List<String> command = new ArrayList<>();
        command.add(Path.of(wrapper).toAbsolutePath().toString());
        command.add("-f");
        command.add(projectDir.resolve("pom.xml").toString());
        command.addAll(List.of(goals));

        Process process = new ProcessBuilder(command).inheritIO().start();
        int exitCode = process.waitFor();
        return exitCode == 0;
    }
}