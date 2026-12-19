public class PublicTests {
    public static void run(Check c) {
        c.test("選課訊息", () -> {
            Course java = new Course("Java Programming", "Dr. Smith");
            Student alice = new Student("Alice", "S12345");
            Check.lines("Student Alice enrolled in Java Programming.", Check.out(() -> alice.enroll(java)));
        });
        c.test("排程用到外層課程名稱", () -> {
            Course java = new Course("Java Programming", "Dr. Smith");
            Course.Schedule s = java.new Schedule("Tuesday", "10:00");
            Check.lines("Schedule: Java Programming on Tuesday at 10:00", Check.out(s::printSchedule));
        });
        c.test("學生資訊", () -> Check.lines("Student: Alice (ID: S12345)", Check.out(() -> new Student("Alice", "S12345").printInfo())));
    }
}
