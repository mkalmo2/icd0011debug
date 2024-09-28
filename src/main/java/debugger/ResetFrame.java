package debugger;

public class ResetFrame {

    public static void main(String[] args) {
        int x = 2;
        int y = 3;

        resetFrameSub(x, y);
    }

    private static void resetFrameSub(int i, int j) {
        int x = interestingMethod(i, j);

        count++;

        System.out.println(x);
    }

    private static int interestingMethod(int x, int y) {
        return x + y;
    }

    private static int count = 0;

}
