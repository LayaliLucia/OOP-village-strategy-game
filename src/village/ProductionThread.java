package village;

public class ProductionThread extends Thread {
    private Village village;
    private boolean running;

    public ProductionThread(Village v){
       village = v;
       running = true;

    }
    public void run() {
        while (running) {
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                running = false;
            }
            village.produceOneCycle();
        }
    }

}
