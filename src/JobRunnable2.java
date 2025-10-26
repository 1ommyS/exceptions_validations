public interface JobRunnable {
    default void execute() {
        consume();
    }
    
    void consume();
}
