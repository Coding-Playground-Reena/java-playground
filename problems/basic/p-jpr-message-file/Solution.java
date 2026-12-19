import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class Solution {
    public static void main(String[] args) throws IOException {
        Scanner scn = new Scanner(System.in);
        System.out.print("Please enter your message: ");
        String msg = scn.nextLine();
        Path file = Path.of("message.txt");
        Files.writeString(file, msg);
        System.out.println("Your message has been saved.");
        System.out.println("--- Reading from file ---");
        System.out.println(Files.readString(file));
    }
}
