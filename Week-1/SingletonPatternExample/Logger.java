package SingletonPatternExample;

public class Logger {
    private static volatile Logger logger;
    private Logger(){}

    public static Logger getLogger(){
        if(logger == null){
            synchronized (Logger.class){
                if(logger==null){
                    logger = new Logger();
                }
            }
        }
        
        return logger;
    }

    public static void main(String[] args) {
        Logger logger1 = Logger.getLogger();
        Logger logger2 = Logger.getLogger();

        System.out.println(logger1 == logger2);
    }
    
}
