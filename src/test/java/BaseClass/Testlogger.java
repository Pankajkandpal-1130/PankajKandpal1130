package BaseClass;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Testlogger {

   
    private static final Logger logger = LogManager.getLogger(Testlogger.class);

    public static void main(String[] args) {
        logger.info("Test execution started");
        logger.debug("This is a debug message");
        logger.error("An error occurred during the test");
        logger.info("Test execution finished");
    }
}
