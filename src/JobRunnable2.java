public interface JobRunnable2 {
    default void execute() {
        consume();
    }
    
    void consume();
}
