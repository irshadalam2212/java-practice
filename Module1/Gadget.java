package Module1;

public class Gadget {
    public static void main(String[] args) {
        MobilePhone mobile1 = new MobilePhone("Realme", "RMX5171", 78, true);

        mobile1.powerOn();
        mobile1.powerOff();
        mobile1.chargeBattery();
        mobile1.useMobile();
    }
}

class MobilePhone {
    private String brand;
    private String model;
    private int batteryPercentage;
    private boolean powerStatus;

    MobilePhone(String brand, String model, int batteryPercentage, boolean powerStatus) {
        this.brand = brand;
        this.model = model;
        this.batteryPercentage = batteryPercentage;
        this.powerStatus = powerStatus;
    }

    public void powerOn() {
        if (powerStatus) {
            System.out.println("Phone is already ON.");
            return;
        }
        if (batteryPercentage > 0) {
            this.powerStatus = true;
            System.out.println("Power on");
        } else {
            System.out.println("Battery low, Please charge plug it into charging.");
            return;
        }
    }

    public void powerOff() {
        if (!powerStatus) {
            System.out.println("Phone is already OFF.");
            return;
        }
        this.powerStatus = false;
        System.out.println("Power off");
    }

    public void chargeBattery() {
        if (batteryPercentage >= 100) {
            System.out.println("Battery already full.");
            return;
        }
        batteryPercentage = Math.min(100, batteryPercentage + 10);
        System.out.println("Battery charged to " + batteryPercentage + "%");
    }

    public void useMobile() {
    if (!powerStatus) {
        System.out.println("Phone is OFF.");
        return;
    }
    if (batteryPercentage == 0) {
        System.out.println("Battery empty.");
        powerOff();
        return;
    }

    batteryPercentage--;

    System.out.println("Using phone...");
}

    public void displayDetails() {

        System.out.println("Brand : " + brand);
        System.out.println("Model : " + model);
        System.out.println("Battery : " + batteryPercentage + "%");
        System.out.println("Power : " + (powerStatus ? "ON" : "OFF"));
    }
}