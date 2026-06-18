package Prototype;

public class Thor extends Avenger{
    String planet;

    public Thor(Thor av) {
        super(av);
        this.planet=av.planet;
    }

    public Thor(String name, String power, int age,String planet) {
        super(name, power, age);
        this.planet=planet;
    }
    public Thor clone() {
        return new Thor(this);
    }
}
