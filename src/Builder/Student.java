package Builder;

import java.util.HashMap;

public class Student {
    String name;
    int dob;
    int age;
    int gradYear;
    double psp;


    private Student(Builder hm){
        this.psp=hm.psp;
        this.name=hm.name;
        this.age=hm.age;
        this.dob=hm.dob;
        this.gradYear=hm.gradYear;
    }
    static Builder getHelper(){
        return new Builder();
    }
    static Student createObject(Builder b){
        return new Student(b);
    }

    //Builder Class Start
    static class Builder {
        String name;
        int dob;
        int age;
        int gradYear;
        double psp;
        public int getAge() {
            return age;
        }

        public Builder setAge(int age) {
            this.age = age;
            return this;
        }

        public Builder setDob(int dob) {
            this.dob = dob;
            return this;
        }

        public Builder setGradYear(int gradYear) {
            this.gradYear = gradYear;
            return this;
        }

        public Builder setPsp(double psp) {
            this.psp = psp;
            return this;
        }

        public Builder setName(String name) {
            this.name = name;
            return this;
        }

        public int getDob() {
            return dob;
        }

        public String getName() {
            return name;
        }

        public int getGradYear() {
            return gradYear;
        }

        public double getPsp() {
            return psp;
        }
        public Student createObject(){
            Validation();
            return new Student(this);
        }
        public void Validation(){
            //validation logic
        }
    }
    // builder class end
}
