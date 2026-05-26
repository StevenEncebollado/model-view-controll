package com.auth.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoggerUtil {
    private static final Logger logger = LogManager.getLogger(LoggerUtil.class);

    public static void logLoginAttempt(String username, boolean success) {
        if (success) {
            logger.info("LOGIN_SUCCESS - Usuario: {}", username);
        } else {
            logger.warn("LOGIN_FAILED - Usuario: {}", username);
        }
    }

    public static void logRegister(String username, String email) {
        logger.info("REGISTER_SUCCESS - Username: {}, Email: {}", username, email);
    }

    public static void logRegisterFailed(String username, String reason) {
        logger.warn("REGISTER_FAILED - Username: {}, Reason: {}", username, reason);
    }

    public static void logLogout(String username) {
        logger.info("LOGOUT - Usuario: {}", username);
    }

    public static void logError(String message, Throwable throwable) {
        logger.error(message, throwable);
    }

    public static void logAction(String action, String details) {
        logger.info("ACTION - {}: {}", action, details);
    }

    public static void logInfo(String message) {
        logger.info(message);
    }

    public static void logWarn(String message) {
        logger.warn(message);
    }
}
