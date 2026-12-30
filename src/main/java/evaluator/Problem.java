package evaluator;

/** One HumanEval-X problem, as loaded from the dataset. */
public record Problem(String taskId, String prompt, String solution, String test) {
}