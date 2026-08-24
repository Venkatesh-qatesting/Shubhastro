package epic_ShubhAstro_GenericLibrary;

/**
 * IPathConstants interface stores all test data file paths and constant values
 * used across the framework.
 */
public interface IPathConstants {

    // ==================== FILE PATHS ====================

    String PROPERTIES_FILE_PATH = "./TestData/config.properties";
    String EXCEL_FILE_PATH = "./TestData/TestData.xlsx";
    String SCREENSHOT_PATH = "./Screenshots/";

    // ==================== SHEET NAMES ====================

    String SIGNUP_SHEET = "SignupData";

    // ==================== TIMEOUTS ====================

    int IMPLICIT_WAIT = 10;
    int EXPLICIT_WAIT = 20;
    int PAGE_LOAD_TIMEOUT = 30;

    // ==================== BROWSER CONSTANTS ====================

    String CHROME = "chrome";
    String FIREFOX = "firefox";
    String EDGE = "edge";
}
