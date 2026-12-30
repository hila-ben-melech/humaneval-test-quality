package evaluator;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

/** The mutants created in one PIT run. */
public record PitReport(List<Mutant> mutants) {

    /** Reads the mutations.xml file produced by PIT. */
    public static PitReport read(Path file) throws Exception {
        Document xml = DocumentBuilderFactory.newInstance()
                .newDocumentBuilder()
                .parse(file.toFile());

        NodeList mutations = xml.getElementsByTagName("mutation");

        List<Mutant> mutants = new ArrayList<>();
        for (int i = 0; i < mutations.getLength(); i++) {
            Element mutation = (Element) mutations.item(i);
            mutants.add(new Mutant(
                    Integer.parseInt(text(mutation, "lineNumber")),
                    text(mutation, "description"),
                    mutation.getAttribute("status"),
                    // "detected" also covers mutants that ended in a timeout or a crash.
                    mutation.getAttribute("detected").equals("true")));
        }
        return new PitReport(mutants);
    }

    public int total() {
        return mutants.size();
    }

    public int killed() {
        int killed = 0;
        for (Mutant mutant : mutants) {
            if (mutant.detected()) {
                killed++;
            }
        }
        return killed;
    }

    /** Returns the text inside a child tag, e.g. 14 for <lineNumber>14</lineNumber>. */
    private static String text(Element parent, String tag) {
        return parent.getElementsByTagName(tag).item(0).getTextContent();
    }
}