package SOLID;

public abstract class Bird {
    String name;
    int leg;
    int age;

    public Bird(String name, int leg, int age){
        this.name=name;
        this.age=age;
        this.leg=leg;
    }
    public void eat(){
        System.out.println("Birds are eating");
    }
    public void sleep(){
        System.out.println("Birds are sleeping");
    }
    public abstract void fly();
    public int getAge() {
        return age;
    }

    public int getLeg() {
        return leg;
    }

    public String getName() {
        return name;
    }


}
