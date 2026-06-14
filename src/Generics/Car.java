package Generics;

public class Car {
    public Car() {
    }
    <F> void doSomething(F val){
        System.out.println(val);
    }
}
