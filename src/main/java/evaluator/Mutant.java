package evaluator;

/** One change that PIT made to the solution, and whether the tests noticed it. */
public record Mutant(int line, String description, String status, boolean detected) {
}