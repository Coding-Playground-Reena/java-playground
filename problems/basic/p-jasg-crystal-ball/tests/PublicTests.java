public class PublicTests {
    public static void run(Check c) {
        c.test("sample", () -> Check.tail("In a distant future, the adventurer named Alice, at the age of 16, will change the fate of the world through their love for Programming.", Check.io("Alice\n16\nProgramming\n", () -> Solution.main(new String[0]))));
    }
}
