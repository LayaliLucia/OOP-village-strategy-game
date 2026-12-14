package village;

public class ThreadTest {
    public static void main(String[] args) {
        Village v = new Village(1, "Test village");
        ProductionThread worker = new ProductionThread(v);
        worker.start();
    }

}
