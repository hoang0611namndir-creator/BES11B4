public abstract class Device {
    private int id;
    private String name;
    public abstract void turnOn();
    public abstract void turnOff();

    public Device(int id, String name) {
        this.id = id;
        this.name = name;
    }
}
