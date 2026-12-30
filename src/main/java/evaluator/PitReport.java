package evaluator;

import java.nio.file.Path;

import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

/** Summary of one PIT run: how many mutants were created and how many were caught. */
public record PitReport(int killed, int total) {

    /** Reads the mutations.xml file produced by PIT. */
    public static PitReport read(Path file) throws Exception {
        Document xml = DocumentBuilderFactory.newInstance()
                .newDocumentBuilder()
                .parse(file.toFile());

        NodeList mutations = xml.getElementsByTagName("mutation");
        int total = mutations.getLength();

        int killed = 0;
        for (int i = 0; i < total; i++) {
            Element mutation = (Element) mutations.item(i);
            // "detected" also covers mutants that ended in a timeout or a crash.
            if (mutation.getAttribute("detected").equals("true")) {
                killed++;
            }
        }
        return new PitReport(killed, total);
    }
}