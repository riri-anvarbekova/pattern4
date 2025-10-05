public abstract class Aircraft {
    protected IEngine engine;

    public Aircraft(IEngine engine) {
        this.engine = engine;
    }

    public abstract void fly();
    public abstract void land();
    public abstract void takeOff();
}

