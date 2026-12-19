public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.ordered("Last name: Chen\nFirst name: Wei\nTotal characters (excluding space): 7\nFirst character of first name: W\nUppercase full name: CHEN WEI\nLowercase full name: chen wei", Check.io("Chen Wei\n", () -> Solution.main(new String[0])), "Please enter your full name:"));
    }
}
