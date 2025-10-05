public class Boeing extends Aircraft {

    public Boeing(IEngine engine) {
        super(engine);
    }

    @Override
    public void fly() {
        System.out.println("Boeing is flying.");
    }

    @Override
    public void land() {
        System.out.println("Boeing is landing.");
        engine.stop();
    }

    @Override
    public void takeOff() {
        System.out.println("Boeing is taking off.");
        engine.start();
    }
}

