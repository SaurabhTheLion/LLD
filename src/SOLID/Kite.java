package SOLID;

public class Kite extends Bird{
    public Kite(String name, int leg, int age) {
        super(name, leg, age);
    }

    @Override
    public void fly() {
        System.out.println("Kite is flying");
    }
}
