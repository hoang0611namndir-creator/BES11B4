//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        SmartPhone smartPhone = new SmartPhone(1,"Iphone");
        Laptop laptop = new Laptop(2, "Dell");
        Television television = new Television(3,"LG");
        Device[] devices = {smartPhone, laptop, television};
        for (Device d : devices){
            d.turnOn();d.turnOff();
            if(d instanceof Connectable){
                ((Connectable) d).connectWifi();
            }
            if(d instanceof Chargeable){
                ((Chargeable) d).charge();
            }
        }

    }
}