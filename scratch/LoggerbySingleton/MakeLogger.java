class Logger {

    private static Logger instance;

    private Logger() {
        // Private constructor to prevent instantiation
    }

    public static Logger getInstance() {
       
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }

    public void log(String msg) {
        System.out.println("log: " + msg);
    }

}

public class MakeLogger {

    public static void main(String[] args) {
        Logger logger1 = Logger.getInstance();
        logger1.log("This is the first log message.");

        Logger logger2 = Logger.getInstance();
        logger2.log("This is the second log message.");
        
        System.out.println("Are both log instance the same?" +((logger1 == logger2) ? " Yes" : " No"));
    }
}
