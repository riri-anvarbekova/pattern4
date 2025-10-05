public class JetEngine implements IEngine {
    @Override
    public void start() {
        System.out.println("Jet engine starting");
    }

    @Override
    public void stop() {
        System.out.println("Jet engine stopping");
    }
}
