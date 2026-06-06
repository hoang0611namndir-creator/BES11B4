public class Laptop extends Device implements Connectable, Chargeable{
    public Laptop(int id, String name) {
        super(id, name);
    }

    @Override
    public void charge() {
        System.out.println("Charging");
    }

    @Override
    public void connectWifi() {
        System.out.println("Conected");
    }

    @Override
    public void turnOn() {
        System.out.println("Turn on Laptop");

    }

    @Override
    public void turnOff() {
        System.out.println("Turn off Laptop");

    }
}
