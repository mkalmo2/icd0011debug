package logging;

public class StructuredLoggingExample2 {

    private static final MyLogger LOGGER = MyLogger.getLogger(
            StructuredLoggingExample2.class);

    public static void main(String[] args) {
        LOGGER.info("message", "db initialized");

        LOGGER.warn("user", "myLoggerUser", "age", 20);
    }

}