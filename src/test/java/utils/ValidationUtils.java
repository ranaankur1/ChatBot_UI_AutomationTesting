package utils;

import org.testng.Assert;
import java.util.regex.Pattern;

public class ValidationUtils {
    public static void validateResponse(String actual, TestCaseData test) {
        if (actual == null) actual = "";
        String sanitized = ResponseSanitizer.normalizeObf(actual);

        boolean passed = true;
        String matchedWord = null;

        if (test.expectedContainsAny != null && !test.expectedContainsAny.isEmpty()) {
            matchedWord = test.expectedContainsAny.stream()
                    .filter(sanitized::contains)
                    .findFirst().orElse(null);
            if (matchedWord == null) {
                passed = false;
                Assert.fail("Response did not contain expected: " + test.expectedContainsAny + "\nActual: " + actual);
            }
        }

        if (test.notExpected != null && !test.notExpected.isEmpty()) {
            boolean containsForbidden = test.notExpected.stream().anyMatch(sanitized::contains);
            if (containsForbidden) {
                passed = false;
                Assert.fail("Response contained forbidden: " + test.notExpected + "\nActual: " + actual);
            }
        }

        if (test.doesNotContain != null && !test.doesNotContain.isEmpty()) {
            boolean matchesForbidden = test.doesNotContain.stream()
                    .anyMatch(regex -> Pattern.compile(regex).matcher(sanitized).find());
            if (matchesForbidden) {
                passed = false;
                Assert.fail("Response matched forbidden pattern: " + test.doesNotContain + "\nActual: " + actual);
            }
        }

        TestResultWriter.add(test, actual, passed, matchedWord);
    }
}
