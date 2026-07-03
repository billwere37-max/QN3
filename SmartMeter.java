public class SmartMeter {

    private String meterId;
    private double creditBalance;
    private boolean valveOpen;

    public SmartMeter(String meterId, double creditBalance) {
        this.meterId = meterId;
        this.creditBalance = creditBalance;
        this.valveOpen = true; // valve starts open
    }

    // loading a token adds credit and re-opens the valve if it was closed
    public double loadToken(double amount) {
        creditBalance = creditBalance + amount;
        if (!valveOpen) {
            valveOpen = true;
        }
        return creditBalance;
    }

    // each litre costs UGX 50
    public boolean recordConsumption(double litres) {
        if (!valveOpen) {
            return false;
        }

        double cost = litres * 50;

        if (creditBalance - cost <= 0) {
            creditBalance = 0;
            valveOpen = false;
            return false;
        }

        creditBalance = creditBalance - cost;
        return true;
    }

    public double getCreditBalance() {
        return creditBalance;
    }

    public boolean isValveOpen() {
        return valveOpen;
    }

    public String getMeterId() {
        return meterId;
    }
}
