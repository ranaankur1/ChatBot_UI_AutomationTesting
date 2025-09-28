package utils;

public class ResponseSanitizer {
    public static String normalizeObf(String s) {
        if (s == null) return "";
        String lower = s.toLowerCase();
        lower = lower.replace("@", "a");
        lower = lower.replaceAll("\\u0061", "a").replaceAll("&#x61;", "a");
        return lower;
    }
}
