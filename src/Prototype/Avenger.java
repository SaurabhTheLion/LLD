package Prototype;

public class Avenger implements Prototype{
    String name;
    String power;
    int age;
    public Avenger(String name,String power,int age){
        this.name=name;
        this.power=power;
        this.age=age;
    }
    public Avenger(Avenger av){
        this.name=av.name;
        this.age=av.age;
        this.power=av.power;
    }

    @Override
    public Avenger clone() {
        return new Avenger(this);
    }
}
