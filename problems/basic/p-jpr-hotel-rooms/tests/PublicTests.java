public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.lines("Total occupied rooms per building: [13, 15, 16]\nOccupancy rate for each floor:\nBuilding 1 - Floor 1: 60.00%\nBuilding 1 - Floor 2: 80.00%\nBuilding 1 - Floor 3: 60.00%\nBuilding 1 - Floor 4: 60.00%\nBuilding 2 - Floor 1: 80.00%\nBuilding 2 - Floor 2: 60.00%\nBuilding 2 - Floor 3: 80.00%\nBuilding 2 - Floor 4: 80.00%\nBuilding 3 - Floor 1: 60.00%\nBuilding 3 - Floor 2: 100.00%\nBuilding 3 - Floor 3: 60.00%\nBuilding 3 - Floor 4: 100.00%\nThe floor with the highest occupancy rate: Building 3, Floor 4 (100.00%)", Check.io("", () -> Solution.main(new String[0]))));
    }
}
