public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.ordered("Your message has been saved.\n--- Reading from file ---\nHello Java!", Check.io("Hello Java!\n", () -> Solution.main(new String[0])), "Please enter your message:"));
    }
}
