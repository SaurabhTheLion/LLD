package Builder;

import java.util.HashMap;
import java.util.Objects;

public class Client {
    public static void main(String[] args) {
//        HashMap<String,Objects> hma=new HashMap<>();
//        System.out.println(hma.get("as"));
        // with Helper class
        Student s=Student.getHelper().setName("Saurabh").setAge(23).setPsp(92.21).createObject();
        Student s1=Student.getHelper().setName("Saurabh").setAge(23).setPsp(92.21).createObject();

        //without Helper class
        StudentNew s2=StudentNew.createObj().setName("Saurabh2").setDob(2000).setGradYear(2023);
        StudentNew s3=StudentNew.createObj().setName("Saurabh2").setDob(2000).setGradYear(2023);

    }
}
