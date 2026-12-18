import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Task3 {
    // Read quoted strings as whole tokens, including escaped quotes.
    static final Pattern TOKEN = Pattern.compile("\"(?:\\\\.|[^\"\\\\]++)*+\"|[{}:]|-?\\d+");

    static class Test {
        String id;
        int start = -1;
        int end;
    }

    static Map<Integer, Test> findTests(String json) {
        Map<Integer, Test> tests = new TreeMap<>();
        ArrayDeque<Test> stack = new ArrayDeque<>();
        Matcher tokens = TOKEN.matcher(json);
        String previous = "";
        String key = "";
        while (tokens.find()) {
            String token = tokens.group();
            if (token.equals("{")) {
                stack.push(new Test());
            } else if (token.equals("}")) {
                Test test = stack.pop();
                if (test.id != null && test.start >= 0) {
                    tests.put(test.start, test);
                }
            } else if (token.equals(":")) {
                key = previous;
            } else if (previous.equals(":")) {
                if (key.equals("\"id\"")) {
                    stack.peek().id = token;
                } else if (key.equals("\"value\"")) {
                    stack.peek().start = tokens.start();
                    stack.peek().end = tokens.end();
                }
            }
            previous = token;
        }
        return tests;
    }

    public static void main(String[] args) throws IOException {
        String values = Files.readString(Paths.get(args[0]));
        String tests = Files.readString(Paths.get(args[1]));
        Map<String, String> results = new HashMap<>();
        for (Test test : findTests(values).values()) {
            results.put(test.id, values.substring(test.start, test.end));
        }

        StringBuilder report = new StringBuilder();
        int cursor = 0;
        for (Test test : findTests(tests).values()) {
            if (results.containsKey(test.id)) {
                report.append(tests, cursor, test.start);
                report.append(results.get(test.id));
                cursor = test.end;
            }
        }
        report.append(tests, cursor, tests.length());
        Files.writeString(Paths.get(args[2]), report);
    }
}
