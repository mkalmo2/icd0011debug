package debugger;

public class TryCatch {

    public static void main(String[] args) {
        for (int i = 100; i >= 0; i--) {
            int j = i - 2;

            longAndComplicatedAndSometimesThrows(j, i, getPerson(i));
        }
    }















    private static void longAndComplicatedAndSometimesThrows(int x, int y, Person p) {
        // a lot of code

        int q = x - 4;

        // a lot of code

        int z = 1 / q;

        // a lot of code
    }

    private static Person getPerson(int i) {
        return new Person("Bob", i);
    }

}
