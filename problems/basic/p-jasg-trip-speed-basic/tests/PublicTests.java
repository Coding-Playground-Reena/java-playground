public class PublicTests {
    public static void run(Check c) {
        c.test("sample", () -> Check.tail("Distance traveled: 150.0 km\nTime spent: 2.0 hours\nAverage speed: 75.0 km/h", Check.io("150\n2\n80\n", () -> Solution.main(new String[0]))));
    }
}
