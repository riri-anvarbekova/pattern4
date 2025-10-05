public class Main {
    public static void main(String[] args) {
        IEngine jetEngine = new JetEngine();
        Aircraft boeingWithJet = new Boeing(jetEngine);

        boeingWithJet.takeOff();
        boeingWithJet.fly();
        boeingWithJet.land();

        IEngine turbopropEngine = new TurbopropEngine();
        Aircraft boeingWithTurboprop = new Boeing(turbopropEngine);

        boeingWithTurboprop.takeOff();
        boeingWithTurboprop.fly();
        boeingWithTurboprop.land();
    }
}

