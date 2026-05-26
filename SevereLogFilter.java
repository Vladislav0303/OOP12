import java.io.*;
import java.util.Scanner;

public class SevereLogFilter {
        LogFilter logFilter = (source_file, target_file, level) -> {
            try (FileReader reader = new FileReader(source_file);
            BufferedReader bufferedReader = new BufferedReader(reader);
            Scanner sc = new Scanner(bufferedReader);
            FileWriter fileWriter = new FileWriter(target_file);
            BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
            PrintWriter printWriter = new PrintWriter(bufferedWriter)) {
                while (sc.hasNextLine()) {
                    String line = sc.nextLine();
                    if (line.contains("[" + level + "]")) {
                        printWriter.println(line);
                    }
                }
            } catch (IOException e) {
                System.out.println("Не вірно вказано ім'я файлу " + e.getMessage());
            }
        };
}
