public class PublicTests {
    public static void run(Check c) {
        c.test("各職業基礎攻擊力", () -> {
            Check.eq(40, new Warrior("a").attack());
            Check.eq(25, new Bowman("a").attack());
            Check.eq(30, new Magician("a").attack());
            Check.eq(50, new Thief("a").attack());
            Check.eq(34, new Pirate("a").attack());
            Check.eq("Neo", new Thief("Neo").teammate());
        });
        c.test("隊伍 BUFF：沒有重複職業就是總和", () -> {
            Team t = new Team();
            t.add(new Warrior("w")); t.add(new Thief("t")); t.add(new Magician("m"));
            Check.eq(120, t.attack());
        });
        c.test("同職業多位有額外加成", () -> {
            Team t = new Team();
            t.add(new Warrior("a")); t.add(new Warrior("b")); t.add(new Warrior("c"));
            Check.eq(200, t.attack());
        });
        c.test("成員排序", () -> {
            Team t = new Team();
            t.add(new Pirate("Zed")); t.add(new Warrior("Bob")); t.add(new Warrior("Amy")); t.add(new Bowman("Cat"));
            Check.eq("Amy, Bob, Cat, Zed", t.teammate());
        });
    }
}
