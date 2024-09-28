package debugger;

import java.util.ArrayList;
import java.util.List;

public class SomeoneAddIncorrectValue {

    public static void main(String[] args) {
        // ...

        aLotOfCodeThatAddsElementsToList();

        // ...

        for (String each : list) {
            save(each);
        }
    }

    private static void aLotOfCodeThatAddsElementsToList() {
        addToList(item1);

        for (String item : items) {
            addToList(item);
        }

        addToList(item4);

        addToList(item3);
    }

    private static void addToList(String entry) {
        list.add(entry);
    }

    private static void save(String each) {
        if (each == null) {
            throw new NullPointerException("each is null");
        }
    }

    private static String item1 = "Item 1";
    private static String item2 = "Item 2";
    private static String item3 = "Item 3";
    private static String item4 = null;

    private static List<String> list = new ArrayList<>();

    private static List<String> items = List.of(
            "Item 11", "Item 12", "Item 13", "Item 14", "Item 15", "Item 16");


}
