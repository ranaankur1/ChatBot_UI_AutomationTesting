package utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.util.Arrays;
import java.util.List;

public class TestDataLoader {
    public static List<TestCaseData> load(String path) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            return Arrays.asList(mapper.readValue(new File(path), TestCaseData[].class));
        } catch (Exception e) {
            throw new RuntimeException("Failed to load test data: " + path, e);
        }
    }
}
