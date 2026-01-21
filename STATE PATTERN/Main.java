public class Main {
    public static void main(String[] args) {
        GumbleMachine gumbleMachine = new GumbleMachine(5);
        
        gumbleMachine.insertQuarter();
        gumbleMachine.turnCrank();
        gumbleMachine.insertQuarter();
        
    }
}
