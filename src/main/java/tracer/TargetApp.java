package tracer;

public class TargetApp {
    public static void main(String[] args) throws InterruptedException {
        for (int i = 0; i < 10; i++) {
            runMyTargetProgram(i);
            Thread.sleep(3000);
        }

    }

    public static void runMyTargetProgram(int input) {
        double a = 1;
        double b = 2;

        if (matchesSomeCondition(input)) {
            b = 0;
        }

        Double c = a / b;

        System.out.println(c);
    }

    private static boolean matchesSomeCondition(int input) {
        return input == 3;
    }

}

// java -agentlib:jdwp=transport=dt_socket,server=y,suspend=n,address=*:5005 tracer.TargetApp