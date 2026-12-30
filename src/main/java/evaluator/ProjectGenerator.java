package evaluator;

import java.io.IOException;
import java.nio.file.Path;

/** Turns a problem into a runnable Maven project. */
public interface ProjectGenerator {

    /**
     * Creates a project with the same layout as the example/ folder.
     *
     * @return the project folder, e.g. generated/Java_5
     */
    Path generate(Problem problem) throws IOException;
}