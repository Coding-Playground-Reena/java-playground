public class PublicTests {
    public static void run(Check c) {
        c.test("攝氏轉華氏", () -> {
            TemperatureConverter t = new TemperatureConverter();
            t.setTemperature(30, "C");
            Check.near(86.0, t.toFahrenheit());
            Check.eq("30.0°C = 86.0°F", t.convertAndShow());
        });
        c.test("華氏轉攝氏", () -> {
            TemperatureConverter t = new TemperatureConverter();
            t.setTemperature(98, "F");
            Check.eq("36.7°C = 98.0°F", t.convertAndShow());
        });
    }
}
