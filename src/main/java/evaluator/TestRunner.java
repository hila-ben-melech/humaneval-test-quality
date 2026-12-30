package evaluator;

/** Runs a problem's original tests against a given solution. */
public interface TestRunner {

    /** Returns true if all the original tests pass on this code. */
    boolean passes(Problem problem, String solutionCode) throws Exception;
}