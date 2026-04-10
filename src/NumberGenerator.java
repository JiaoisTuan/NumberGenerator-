public class NumberGenerator implements Runnable {
    private String name;
    Thread myThread;

    public NumberGenerator(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i <= 10; i++) {
                System.out.println(this.name + " - Number" + i +"  - "+ this.hashCode());
                Thread.sleep(500);
            }
        } catch (InterruptedException e) {
            System.out.println("My thread interrupted");

        }


    }


}
