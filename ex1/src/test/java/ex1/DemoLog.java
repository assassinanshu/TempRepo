package ex1;

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;

public class DemoLog {
    static Logger log = Logger.getLogger(DemoLog.class);

    public static void main(String[] args) {
    	PropertyConfigurator.configure("src/main/resources/log4j.properties");
 

        log.info("Starting the application...");
        log.warn("This is a warning message");
        log.error("This is an error message");
        log.info("Application finished successfully.");
    }
}
