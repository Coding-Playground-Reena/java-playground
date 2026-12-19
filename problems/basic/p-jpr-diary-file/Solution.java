import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;

public class Solution {
    public static void main(String[] args) throws IOException {
        Path file = Path.of("diary.txt");
        Files.writeString(file, "Day 1: Today I learned Java file write mode.\n");
        System.out.print(Files.readString(file));
        Files.writeString(file, "Day 2: Today I practiced append mode.\n", StandardOpenOption.APPEND);
        List<String> all = Files.readAllLines(file);
        all.add(0, "=== My Diary ===");
        Files.write(file, all);
        for (String line : Files.readAllLines(file)) System.out.println(line);
    }
}
