package debugger;

public class PrintVsDebugger {

    public static void main(String[] args) {
        int value = 1;

        switch (value) {
            case 1:
                System.out.println("case 1");
            case 2:
                doSomething();
            default:
                doSomethingOther();
        }

    }











    private static void doSomething() {
    }

    private static void doSomethingOther() {
    }


}
