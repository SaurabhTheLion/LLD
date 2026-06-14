package SOLID;

import java.util.ArrayList;
import java.util.List;

public class Client {
    public static void main(String[] args) {
       List<Flyable> birdList=new ArrayList<>();
       birdList.add(new Kite("K1",2,4));
        birdList.add(new Crow("C1",2,2));
        Bird p1=new Penguin("P1",2,1);

    }
    public void doSomething(List<Flyable> lb){
        for(Flyable b: lb){
            b.fly();
        }
    }
}
