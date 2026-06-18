package SOLID;

public class Crow extends Bird implements Flyable{
    Flyer f;
    public Crow(String name, int leg, int age) {
        super(name, leg, age);
        f=new LowFly();
    }

    @Override
    public void fly() {
        f.flyStyle();        
    }
}
