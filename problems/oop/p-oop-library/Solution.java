class Book {
    // TODO: 欄位、static 計數器

    Book(String title, String author) {
        // TODO
    }

    Book(String title) {
        // TODO
    }

    Book(String title, String author, int id) {
        // TODO
    }

    static int getCatalogSize() {
        return 0;
    }

    int getId() {
        return 0;
    }

    String getTitle() {
        return "";
    }

    String info() {
        return "";
    }

    static void reset() {
        // TODO
    }
}

class Member {
    // TODO

    Member(String name) {
        // TODO
    }

    void borrow(Book b) {
        // TODO
    }

    void borrow(int bookId) {
        // TODO
    }

    static int getMemberCount() {
        return 0;
    }

    String profile() {
        return "";
    }

    static void reset() {
        // TODO
    }
}

class Library {
    // TODO: 用 ArrayList 存書與會員（import java.util.ArrayList）

    Library(String name) {
        // TODO
    }

    void addBook(Book b) {
        // TODO
    }

    void register(Member m) {
        // TODO
    }

    Book find(String title) {
        return null;
    }

    Book find(int id) {
        return null;
    }

    boolean lend(Member m, int bookId) {
        return false;
    }

    String stats() {
        return "";
    }
}
