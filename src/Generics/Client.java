package Generics;

public class Client {
    public String name="surabh";
    public static void main(String[] args) {
       Pair<Integer,Integer> p=new Pair<>(2,3);
       Pair p2=new Pair(3,4);

       System.out.println(p2.a + " " +p2.b);
       p.printSomething("Saurabh");
       Car c=new Car();
       c.doSomething(23);

    }
}
