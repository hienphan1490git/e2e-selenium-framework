package utils;

import java.util.logging.LogManager;
import java.util.logging.Logger;

public class Log {
    public static final Logger logger = Logger.getLogger(Log.class.getName());
    public static void info (String message)
    {
        logger.info(message);
    }
}
