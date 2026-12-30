package evaluator;

import java.util.List;
import java.util.Map;

/** One way of measuring test quality, e.g. mutation testing or coverage. */
public interface Check {

    String name();

    /** Each map is one CSV row: column name -> value. */
    List<Map<String, String>> run(Problem problem) throws Exception;
}