package Builder;

import lombok.Getter;

@Getter

public class StudentNew {
    String name;
    int dob;
    int age;
    int gradYear;
    double psp;
    private StudentNew(){
    }
    public StudentNew setAge(int age) {
        //we can validate here
        this.age = age;
        return this;
    }

    public StudentNew setDob(int dob) {
        this.dob = dob;
        return this;
    }

    public StudentNew setGradYear(int gradYear) {
        this.gradYear = gradYear;
        return this;
    }

    public StudentNew setName(String name) {
        this.name = name;
        return this;
    }

    public StudentNew setPsp(double psp) {
        this.psp = psp;
        return this;
    }
    public static StudentNew createObj(){
        return new StudentNew();
    }

}
