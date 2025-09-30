package logging;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Map;

public class MyLogger {

    private final Logger backingLogger;
    private static final ObjectMapper objectMapper = new ObjectMapper();

    private MyLogger(final Class<?> clazz) {
        backingLogger = LogManager.getLogger(clazz);
    }

    public static MyLogger getLogger(final Class<?> clazz) {
        return new MyLogger(clazz);
    }

    public void warn(String key, Object value) {
        backingLogger.warn(toJson(Map.of(key, value)));
    }

    // same approach as Map.of()
    public void warn(String key, Object value, String key2, Object value2) {
        backingLogger.warn(toJson(Map.of(key, value, key2, value2)));
    }

    public void info(String key, Object value) {
        backingLogger.info(toJson(Map.of(key, value)));
    }

    public void info(String key, Object value, String key2, Object value2) {
        backingLogger.info(toJson(Map.of(key, value, key2, value2)));
    }

    private String toJson(Map<String, Object> map) {
        try {
            return objectMapper.writeValueAsString(map);
        } catch (JsonProcessingException e) {
            return map.toString();
        }
    }

}
