public class PublicTests {
    public static void run(Check c) {
        c.test("sample", () -> Check.tail("Distance traveled: 150.0 km\nTime spent: 2.0 hours\nAverage speed: 75.0 km/h\nIs average speed greater than speed limit? false\nIs average speed equal to speed limit? false\nIs average speed less than speed limit? true", Check.io("150.0\n2.0\n80.0\n", () -> Solution.main(new String[0]))));
    }
}
