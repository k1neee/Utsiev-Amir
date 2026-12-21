interface CallCapable {
    boolean call();
}

interface PhotoCapable {
    boolean takePhoto();
}

abstract class Phone implements CallCapable, PhotoCapable {
    private int battery;

    Phone(int initial) {
        battery = Math.min(100, Math.max(initial, 0));
    }

    public int getBattery() {
        return battery;
    }

    public void charge(int units) {
        if (units > 0) battery += Math.min(100 - battery, units);
    }

    protected abstract int callCost();
    protected abstract int photoCost();

    private boolean spend(int units) {
        if (battery < units) return false;
        battery -= units;
        return true;
    }

    public boolean call() {
        return spend(callCost());
    }

    public boolean takePhoto() {
        return spend(photoCost());
    }
}

class BasicPhone extends Phone {
    BasicPhone(int initial) { super(initial); }
    @Override protected int callCost() { return 10; }
    @Override protected int photoCost() { return 5; }
}

class EcoPhone extends Phone {
    EcoPhone(int initial) { super(initial); }
    @Override protected int callCost() { return 6; }
    @Override protected int photoCost() { return 3; }
}

public class Устройства {
    static int callAll(CallCapable[] devices) {
        int calls = 0;
        for (CallCapable device : devices) {
            if (device.call()) calls++;
        }
        return calls;
    }

    static int photographAll(PhotoCapable[] devices) {
        int photos = 0;
        for (PhotoCapable device : devices) {
            if (device.takePhoto()) photos++;
        }
        return photos;
    }

    static void check(boolean ok) {
        if (!ok) throw new AssertionError("Проверьте расход заряда");
    }

    public static void main(String[] args) {
        BasicPhone basic = new BasicPhone(17);
        Phone phone = basic;
        CallCapable dialer = basic;
        PhotoCapable camera = basic;
        check(dialer.call() && phone.getBattery() == 7);
        check(camera.takePhoto() && phone.getBattery() == 2);
        EcoPhone eco = new EcoPhone(11);
        Phone[] group = {basic, eco};
        check(callAll(group) == 1 && eco.getBattery() == 5);
        check(photographAll(group) == 1 && eco.getBattery() == 2);
        check(callAll(group) == 0 && photographAll(group) == 0);
        for (Phone device : group) {
            check(device.getBattery() == 2);
            device.charge(15);
            check(device.getBattery() == 17);
        }
        check(callAll(group) == 2 && photographAll(group) == 2);
        check(basic.getBattery() == 2 && eco.getBattery() == 8);
        for (Phone device : group) {
            device.charge(120);
            check(device.getBattery() == 100);
            System.out.println(device.getClass().getSimpleName() + ": " + device.getBattery() + "%");
        }
    }
}
