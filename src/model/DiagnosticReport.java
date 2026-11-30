package model;

import java.util.Collections;
import java.util.List;
import java.util.Map;


public class DiagnosticReport {
    private final List<LogEntry> entries;
    private final Map<Severity, Integer> statistics;

    public DiagnosticReport(List<LogEntry> entries,
                            Map<Severity, Integer> statistics) {
        this.entries = Collections.unmodifiableList(entries);
        this.statistics = Collections.unmodifiableMap(statistics);
    }

    public List<LogEntry> getEntries() {
        return entries;
    }

    public Map<Severity, Integer> getStatistics() {
        return statistics;
    }

    public void printReport() {
        System.out.println("\nСтатистика записей:");
        statistics.forEach((severity, count) ->
                System.out.println(severity + ": " + count));

        System.out.println("\nОбнаруженные проблемы:");
        if (entries.isEmpty()) {
            System.out.println("Проблем не обнаружено.");
        } else {
            entries.forEach(System.out::println);
        }
    }
}