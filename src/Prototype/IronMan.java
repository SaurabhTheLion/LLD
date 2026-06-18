package Prototype;

public class IronMan extends Avenger{
    String tool;
    public IronMan(IronMan av) {
        super(av);
        this.tool=av.tool;
    }

    public IronMan(String name, String power, int age,String tool) {
        super(name, power, age);
        this.tool=tool;

    }
    public IronMan clone() {
        return new IronMan(this);
    }
}
