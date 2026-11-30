import service.LogReader;
import service.LogAnalyzer;
import model.DiagnosticReport;
import java.nio.file.Path;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите путь к лог-файлу: ");
        String filepath = scanner.nextLine().trim();

        if (filepath.isEmpty()) {
            System.out.println("Путь к файлу не указан.");
            return;
        }

        LogReader reader = new LogReader();
        var lines = reader.readLogFile(Path.of(filepath));

        if (lines.isEmpty()) {
            System.out.println("Файл пуст или не найден.");
            return;
        }

        LogAnalyzer analyzer = new LogAnalyzer();
        DiagnosticReport report = analyzer.analyze(lines);

        System.out.println("\nФайл: " + filepath);
        report.printReport();

        System.out.println("\nОтчёт сформирован.");
    }
}