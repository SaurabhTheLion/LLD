package Generics;

import java.util.Collection;

public class Pair<T,V>{
    T a;
    V b;
    int name=34;
    Pair(T a,V b){
        this.a=a;
        this.b=b;
    }

    public T getA() {
        return a;
    }

    public V getB() {
        return b;
    }

    public  int getName() {
        return name;
    }
    public <E> void  printSomething(E val){
        System.out.println(val);

    }
//    public static <X> void Sadf(X val){
//        System.out.println("Hi am static");
//    }
   public <X extends Number>  void Addition(X val1,X val2){
        System.out.println(val1.intValue()+val2.intValue());
    }
}
