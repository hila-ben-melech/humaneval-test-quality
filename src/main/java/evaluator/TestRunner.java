package evaluator;

/** Runs a problem's original tests against a given solution. */
public interface TestRunner {

    TestStatus run(Problem problem, String solutionCode) throws Exception;
}