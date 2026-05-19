public class Main {
    public static void main(String[] args) {
        EagerSingleton eager1 = EagerSingleton.getInstance();
        EagerSingleton eager2 = EagerSingleton.getInstance();
        System.out.println("EagerSingleton same instance: " + (eager1 == eager2));

    }
}