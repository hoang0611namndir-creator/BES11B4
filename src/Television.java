public class Television extends Device implements Connectable{
    public Television(int id, String name) {
        super(id, name);
    }

    @Override
    public void connectWifi() {
        System.out.println("Conected");
    }

    @Override
    public void turnOn() {
        System.out.println("Turn on Televison");

    }

    @Override
    public void turnOff() {
        System.out.println("Turn off Televison");
    }
}
