public class PublicTests {
    public static void run(Check c) {
        c.test("not-student", () -> Check.tail("Register failed. You are not a student.", Check.io("false\n3\ntrue\n", () -> Solution.main(new String[0]))));
        c.test("bad-grade", () -> Check.tail("Register failed. Invalid grade.", Check.io("true\n5\ntrue\n", () -> Solution.main(new String[0]))));
        c.test("no-recommend", () -> Check.tail("Register failed. You need the recommendation.", Check.io("true\n1\nfalse\n", () -> Solution.main(new String[0]))));
    }
}
