package Prototype;

public class Client {
    public static void main(String[] args) {
        Avenger A1=new Avenger("IronMan","Laser",50);
        Avenger A2=new Avenger(A1);
        IronMan I=new IronMan("Tony","Laser",50,"Jarvis");
        IronMan I2=new IronMan(I);
        copy(A1);
    }
    public static void copy(Avenger avenger){
        Avenger Acopy=avenger.clone();

    }

}
