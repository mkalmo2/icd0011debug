package logging;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.message.ObjectMessage;


import java.util.HashMap;
import java.util.Map;

public class StructuredLoggingExample1 {

    private static final Logger LOGGER = LogManager.getLogger(
            StructuredLoggingExample1.class);

    public static void main(String[] args) {
        Map<String, Object> logData = new HashMap<>();
        logData.put("message", "this is test");
        logData.put("age", 25);

        LOGGER.warn(new ObjectMessage(logData));
    }

}