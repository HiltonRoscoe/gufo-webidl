package com.hiltonroscoe.gufo.webidl;

import com.hiltonroscoe.gufo.harness.eventb.CamilleToRodin;
import com.hiltonroscoe.gufo.harness.eventb.EventBText;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Camille developments for a supplied dictionary argument and for an omitted
 * dictionary argument. Rodin saves are generated in a temporary directory.
 */
class EventBBehaviorTest {

    private static final Path ROOT = Path.of(System.getProperty("project.root", ".")).toAbsolutePath();
    private static final String VOCABULARY = "https://hiltonroscoe.com/ns/gufo/eventb-coverage#";
    private static final Pattern ROW = Pattern.compile(
            "(?m)^(webidl:EventB-[A-Za-z0-9_-]+ a ebcov:EventBCoverage ;.*?)(?=^webidl:EventB-|\\z)",
            Pattern.DOTALL);

    @Test
    void developmentsMatchTheRegistry() throws Exception {
        String registry = Files.readString(ROOT.resolve("eventb/behavior-coverage.ttl"), StandardCharsets.UTF_8);
        assertTrue(registry.contains("owl:imports <" + VOCABULARY + ">"));
        assertTrue(registry.contains("not-imported https://hiltonroscoe.com/ns/gufo/webidl#types"));
        assertFalse(registry.contains("ebcov:rodinComponent \"SupplyDefault.bum\" ;\n    ebcov:rodinElement \"supplyDefault\" ;\n    ebcov:refines \"convert\""));

        assertEquals(
                List.of("phase=pending", "value∈DictionaryValue", "omitted∈BOOL", "omitted=FALSE"),
                guards(ROOT.resolve("eventb/dictionary-conversion/ConvertArgument.camille")));
        assertEquals(List.of("phase ≔ converted"),
                actions(ROOT.resolve("eventb/dictionary-conversion/ConvertArgument.camille")));
        assertEquals(
                List.of("phase=pending", "value∈DictionaryValue", "omitted∈BOOL", "omitted=TRUE"),
                guards(ROOT.resolve("eventb/dictionary-default/SupplyDefault.camille")));
        assertEquals(List.of("phase ≔ defaulted"),
                actions(ROOT.resolve("eventb/dictionary-default/SupplyDefault.camille")));

        Set<String> conversion = check(registry, ROOT.resolve("eventb/dictionary-conversion"), Set.of(
                "DictionaryConversion.buc", "ConvertArgument.bum", "ConvertArgument_flag.bum"));
        assertTrue(conversion.contains("webidl:EventB-convert"));
        assertTrue(conversion.contains("webidl:EventB-dictionary-return"));
        assertFalse(conversion.contains("webidl:EventB-supply-default"));

        Set<String> defaults = check(registry, ROOT.resolve("eventb/dictionary-default"), Set.of(
                "DictionaryDefault.buc", "SupplyDefault.bum", "SupplyDefault_flag.bum"));
        assertTrue(defaults.contains("webidl:EventB-supply-default"));
        assertTrue(defaults.contains("webidl:EventB-constructor-outcome"));
        assertFalse(defaults.contains("webidl:EventB-convert"));

        walk("converted");
        walk("defaulted");
        assertReasonedModulesOmitTheVocabulary();
    }

    private static Set<String> check(String registry, Path source, Set<String> components) throws Exception {
        Path generated = Files.createTempDirectory("webidl-eventb");
        CamilleToRodin.translate(source, generated);
        return EventBText.check(generated, rowsFor(registry, components), "webidl:EventB-");
    }

    private static String rowsFor(String registry, Set<String> components) {
        Matcher rows = ROW.matcher(registry);
        StringBuilder kept = new StringBuilder();
        while (rows.find()) {
            String row = rows.group(1);
            boolean formal = row.contains("ebcov:status \"context\"")
                    || row.contains("ebcov:status \"machine\"")
                    || row.contains("ebcov:status \"refinement\"");
            if (!formal || components.stream().anyMatch(component ->
                    row.contains("ebcov:rodinComponent \"" + component + "\""))) {
                kept.append(row);
                if (!row.endsWith("\n")) {
                    kept.append('\n');
                }
            }
        }
        return kept.toString();
    }

    private static void walk(String after) {
        State start = new State("pending", false);
        assertTrue(glue(start, after));
        assertTrue(start.phase.equals("pending"));
        State done = new State(after, true);
        assertTrue(glue(done, after));
        assertFalse(done.phase.equals("pending"));
    }

    private static boolean glue(State state, String after) {
        return state.phase.equals(after) == state.flag;
    }

    private static void assertReasonedModulesOmitTheVocabulary() throws Exception {
        List<Path> reasoned = new ArrayList<>();
        try (Stream<Path> ontology = Files.list(ROOT.resolve("ontology"));
                Stream<Path> questions = Files.list(ROOT.resolve("cq"))) {
            ontology.filter(path -> path.toString().endsWith(".ttl")).forEach(reasoned::add);
            questions.filter(path -> path.toString().endsWith(".ttl")).forEach(reasoned::add);
        }
        assertFalse(reasoned.isEmpty());
        for (Path file : reasoned) {
            String text = Files.readString(file, StandardCharsets.UTF_8);
            assertFalse(text.contains(VOCABULARY), file.toString());
        }
    }

    private static List<String> guards(Path camille) throws Exception {
        return formulas(camille, "@grd_");
    }

    private static List<String> actions(Path camille) throws Exception {
        return formulas(camille, "@act_");
    }

    private static List<String> formulas(Path camille, String labelPrefix) throws Exception {
        List<String> found = new ArrayList<>();
        for (String line : Files.readAllLines(camille, StandardCharsets.UTF_8)) {
            String trimmed = line.trim();
            if (!trimmed.startsWith(labelPrefix)) {
                continue;
            }
            int space = trimmed.indexOf(' ');
            String formula = space < 0 ? "" : trimmed.substring(space + 1).trim();
            int comment = formula.indexOf("/*");
            if (comment >= 0) {
                formula = formula.substring(0, comment).trim();
            }
            found.add(formula);
        }
        return found;
    }

    private record State(String phase, boolean flag) {
    }
}
