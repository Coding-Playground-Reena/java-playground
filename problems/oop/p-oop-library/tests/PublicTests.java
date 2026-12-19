public class PublicTests {
    public static void run(Check c) {
        c.test("自動遞增的 id 與 info", () -> {
            Book.reset(); Member.reset();
            Book a = new Book("Design Patterns", "GoF");
            Book b = new Book("Refactoring");
            Check.eq("Book[id=1, title=Design Patterns, author=GoF]", a.info());
            Check.eq("Book[id=2, title=Refactoring, author=Unknown]", b.info());
        });
        c.test("指定 id；重複的 id 改用自動遞增", () -> {
            Book.reset(); Member.reset();
            Book a = new Book("Clean Code", "Robert C. Martin", 101);
            Book b = new Book("Other", "X", 101);
            Check.eq(101, a.getId());
            Check.yes(b.getId() != 101, "重複的 id 應該改用自動遞增");
        });
        c.test("借書與統計", () -> {
            Book.reset(); Member.reset();
            Library lib = new Library("City Library");
            lib.addBook(new Book("Design Patterns", "GoF"));
            lib.addBook(new Book("Clean Code", "Robert C. Martin", 101));
            Member alice = new Member("Alice");
            lib.register(alice);
            Check.yes(lib.lend(alice, 101), "id=101 應該借得到");
            alice.borrow(lib.find("Design Patterns"));
            Check.eq("Member[name=Alice, borrowed=2]", alice.profile());
            Check.eq("Library Stats - books: 2, members: 1", lib.stats());
        });
        c.test("找不到書：回傳 false 並印出訊息", () -> {
            Book.reset(); Member.reset();
            Library lib = new Library("L");
            Member bob = new Member("Bob");
            boolean[] r = new boolean[1];
            String out = Check.out(() -> r[0] = lib.lend(bob, 999));
            Check.lines("Book with id=999 not found.", out);
            Check.no(r[0], "找不到時應回傳 false");
            Check.eq("Member[name=Bob, borrowed=0]", bob.profile());
        });
    }
}
