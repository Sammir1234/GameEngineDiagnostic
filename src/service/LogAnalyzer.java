package service;

import model.*;
import java.util.*;
import java.util.regex.Pattern;


public class LogAnalyzer {
    private static final Pattern ERROR_PATTERN = Pattern.compile("\\bERROR\\b");
    private static final Pattern WARNING_PATTERN = Pattern.compile("\\bWARN(ING)?\\b");
    private static final Pattern INFO_PATTERN = Pattern.compile("\\bINFO\\b");

    public DiagnosticReport analyze(List<String> lines) {
        List<LogEntry> entries = new ArrayList<>();
        Map<Severity, Integer> stats = new HashMap<>();

        for (Severity s : Severity.values()) {
            stats.put(s, 0);
        }

        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i);
            Severity severity = detectSeverity(line);
            stats.merge(severity, 1, Integer::sum);

            if (severity == Severity.ERROR || severity == Severity.WARNING) {
                entries.add(new LogEntry(i + 1, line.trim(),
                        severity, classifyIssue(line)));
            }
        }

        return new DiagnosticReport(entries, stats);
    }

    private Severity detectSeverity(String line) {
        String upper = line.toUpperCase();
        if (ERROR_PATTERN.matcher(upper).find()) return Severity.ERROR;
        if (WARNING_PATTERN.matcher(upper).find()) return Severity.WARNING;
        if (INFO_PATTERN.matcher(upper).find()) return Severity.INFO;
        return Severity.UNKNOWN;
    }


    private IssueCategory classifyIssue(String message) {
        String text = message.toLowerCase();
        if (containsAny(text, "compile", "compilation"))
            return IssueCategory.COMPILATION;
        if (containsAny(text, "resource", "texture", "file"))
            return IssueCategory.RESOURCE;
        if (containsAny(text, "config", "setting"))
            return IssueCategory.CONFIGURATION;
        if (containsAny(text, "runtime", "exception", "crash"))
            return IssueCategory.RUNTIME;
        return IssueCategory.UNDEFINED;
    }

    private boolean containsAny(String text, String... keywords) {
        for (String k : keywords) {
            if (text.contains(k)) return true;
        }
        return false;
    }
}