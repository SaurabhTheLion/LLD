package SOLID;

public class Crow extends Bird{
    public Crow(String name, int leg, int age) {
        super(name, leg, age);
    }

    @Override
    public void fly() {
        System.out.println("Crow can fly");
    }
}
