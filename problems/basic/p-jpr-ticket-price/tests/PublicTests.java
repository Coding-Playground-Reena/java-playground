public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.ordered("Child Ticket: 50 dollar", Check.io("10\ntrue\n", () -> Solution.main(new String[0])), "Age:", "Are you a student?"));
        c.test("sample-2", () -> Check.ordered("Student Ticket: 100 dollar", Check.io("18\ntrue\n", () -> Solution.main(new String[0])), "Age:", "Are you a student?"));
        c.test("sample-3", () -> Check.ordered("Full Ticket: 200 dollar", Check.io("30\nfalse\n", () -> Solution.main(new String[0])), "Age:", "Are you a student?"));
    }
}
