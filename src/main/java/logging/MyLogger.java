package logging;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.message.ObjectMessage;

import java.util.Map;

public class MyLogger {

    private final Logger backingLogger;

    private MyLogger(final Class<?> clazz) {
        backingLogger = LogManager.getLogger(clazz);
    }

    public static MyLogger getLogger(final Class<?> clazz) {
        return new MyLogger(clazz);
    }

    public void warn(String key, Object value) {
        backingLogger.warn(new ObjectMessage(Map.of(key, value)));
    }

    // same approach as Map.of()
    public void warn(String key, Object value, String key2, Object value2) {
        backingLogger.warn(new ObjectMessage(Map.of(key, value, key2, value2)));
    }

    public void info(String key, Object value) {
        backingLogger.info(new ObjectMessage(Map.of(key, value)));
    }


}
