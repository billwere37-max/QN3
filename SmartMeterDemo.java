public class SmartMeterDemo {
    public static void main(String[] args) {
        SmartMeter meter = new SmartMeter("MTR001", 1000);

        System.out.println("Dispensed 5L? " + meter.recordConsumption(5));
        System.out.println("Balance: " + meter.getCreditBalance());

        System.out.println("Dispensed 30L? " + meter.recordConsumption(30)); // exhausts credit
        System.out.println("Valve open? " + meter.isValveOpen());

        meter.loadToken(2000);
        System.out.println("Valve open after loading token? " + meter.isValveOpen());
    }
}
