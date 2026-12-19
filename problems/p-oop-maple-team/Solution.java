import java.util.List;

abstract class Hero {
    abstract int attack();

    abstract String teammate();

    // TODO: 你可以在這裡增加需要的方法（例如 rank()）
    int rank() {
        return 0;
    }
}

class Warrior extends Hero {
    Warrior(String nickname) {
        // TODO
    }

    int attack() {
        return 0;
    }

    String teammate() {
        return "";
    }
}

class Bowman extends Hero {
    Bowman(String nickname) {
        // TODO
    }

    int attack() {
        return 0;
    }

    String teammate() {
        return "";
    }
}

class Magician extends Hero {
    Magician(String nickname) {
        // TODO
    }

    int attack() {
        return 0;
    }

    String teammate() {
        return "";
    }
}

class Thief extends Hero {
    Thief(String nickname) {
        // TODO
    }

    int attack() {
        return 0;
    }

    String teammate() {
        return "";
    }
}

class Pirate extends Hero {
    Pirate(String nickname) {
        // TODO
    }

    int attack() {
        return 0;
    }

    String teammate() {
        return "";
    }
}

class Team extends Hero {
    Team() {
        // TODO
    }

    void add(Hero member) {
        // TODO
    }

    int attack() {
        return 0;
    }

    String teammate() {
        return "";
    }
}

class Ranking {
    static String rank(List<Hero> heroes) {
        return "";
    }
}
