package RunTime;
import SOLID.Bird;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;

public class Client {
    public static void main(String[] args) {
//        doSomething(new Sedan());
//        System.out.println(Thread.currentThread().getName());
        int[] nums={2,3,1};
        Arrays.sort(nums);
        System.out.println(nums[0]);

    }
    static void doSomething(Car c){
        c.start();
    }
}
