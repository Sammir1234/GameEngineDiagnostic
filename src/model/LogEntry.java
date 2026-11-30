package model;


public class LogEntry {
    private final int lineNumber;
    private final String rawMessage;
    private final Severity severity;
    private final IssueCategory category;

    public LogEntry(int lineNumber, String rawMessage,
                    Severity severity, IssueCategory category) {
        this.lineNumber = lineNumber;
        this.rawMessage = rawMessage;
        this.severity = severity;
        this.category = category;
    }

    public int getLineNumber() {
        return lineNumber;
    }

    public String getRawMessage() {
        return rawMessage;
    }

    public Severity getSeverity() {
        return severity;
    }

    public IssueCategory getCategory() {
        return category;
    }

    @Override
    public String toString() {
        return String.format("Строка %d: %s — %s",
                lineNumber, severity, category);
    }
}