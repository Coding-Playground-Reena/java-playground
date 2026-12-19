import java.util.List;

abstract class Pancake {
    Pancake(String... toppings) {
        // TODO
    }

    abstract int price();

    String name() {
        return "";
    }

    // TODO: 你可以增加需要的 protected 方法與欄位
}

class SweetPancake extends Pancake {
    SweetPancake(String... toppings) {
        super(toppings);
    }

    int price() {
        return 0;
    }
}

class SavoryPancake extends Pancake {
    SavoryPancake(String... toppings) {
        super(toppings);
    }

    int price() {
        return 0;
    }
}

class Receipt {
    static String receipt(List<Pancake> items) {
        return "";
    }
}
