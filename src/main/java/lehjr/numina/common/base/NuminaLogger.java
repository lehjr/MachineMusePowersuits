package lehjr.numina.common.base;

import lehjr.numina.client.config.NuminaClientConfig;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Logger access class. May become more fleshed out in the future.
 *
 * @author MachineMuse
 * <p>
 * <p>
 * Ported to Java by lehjr on 10/23/16.
 */
public final class NuminaLogger {
    public static final Logger logger = LogManager.getLogger("MachineMuse");
//    public static final Logger logger = LogUtils.getLogger();

    public static void logDebug(String string) {
        boolean debugging = false;
        try {
            if(NuminaClientConfig.enableDebugging()) {
                debugging = true;
            }
        } catch (Throwable ignored) {
        }
        if (debugging) {
            logger.info(string);
        }
    }

    public static void logError(String string) {
        logger.warn(string);
    }

    public static Logger getLogger() {
        return logger;
    }

    public static void logException(String string, Throwable exception) {
        logger.warn(string);
        exception.printStackTrace();
    }
}