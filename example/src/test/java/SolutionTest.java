import org.junit.jupiter.api.Test;

/** Lets JUnit run the original HumanEval-X tests, which are written as a main method. */
class SolutionTest {

    @Test
    void originalTests() {
        Main.main(new String[0]);
    }
}