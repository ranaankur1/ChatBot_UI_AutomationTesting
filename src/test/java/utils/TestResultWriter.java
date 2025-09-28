package utils;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.File;
import java.io.FileWriter;
import java.util.*;

public class TestResultWriter {
    private static final List<Map<String, Object>> rows = new ArrayList<>();

    public static void add(TestCaseData test, String actual, boolean passed, String matchedWord) {
        Map<String, Object> r = new HashMap<>();
        r.put("id", test.id);
        r.put("language", test.language);
        r.put("input", test.input);
        r.put("expectedContainsAny", test.expectedContainsAny);
        r.put("notExpected", test.notExpected);
        r.put("doesNotContain", test.doesNotContain);
        r.put("actual", actual);
        r.put("matchedWord", matchedWord);
        r.put("passed", passed);
        r.put("timestamp", new Date().toString());
        rows.add(r);
    }

    public static void save(String path) {
        try {
            File f = new File(path);
            if (f.getParentFile() != null) f.getParentFile().mkdirs();
            try (FileWriter fw = new FileWriter(f)) {
                Gson g = new GsonBuilder().setPrettyPrinting().create();
                g.toJson(rows, fw);
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to save test results", e);
        }
    }

    public static void clear() {
        rows.clear();
    }
}