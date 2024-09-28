package debugger;

public class ReturnInsteadOfComment {

    public static void main(String[] args) {
        methodWithSideEffects();
    }

    private static void methodWithSideEffects() {

        int x = calculateSomeValue();

        // return;

        // a lot of code that has side effects

        saveData();

        sendEmails();

        // ...
    }





    private static int calculateSomeValue() {
        return 0;
    }

    private static void sendEmails() {
    }

    private static void saveData() {
    }

}
