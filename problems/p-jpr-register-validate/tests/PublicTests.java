public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.ordered("Welcome, Alice\nYour email is: alice@gmail.com", Check.io(" Alice, alice@gmail.com \n", () -> Solution.main(new String[0])), "Please input your name and email:"));
        c.test("sample-2", () -> Check.ordered("Name cannot be empty", Check.io(" , a@b.c\n", () -> Solution.main(new String[0])), "Please input your name and email:"));
        c.test("sample-3", () -> Check.ordered("Invalid Email", Check.io("Bob, bobmail\n", () -> Solution.main(new String[0])), "Please input your name and email:"));
    }
}
