public class Employee {
     String firstNaame, lastName;
     String title, address, sex;
     int age;

    Employee() {
        firstNaame = "N/A";
        lastName = "N/A";
        title = "N/A";
        address = "N/A";
        sex = "N/A";
        age = 0;
    }
    Employee(String firstNaame, String lastName, String title) {
        this.firstNaame = firstNaame;
        this.lastName = lastName;
        this.title = title;
        address = "N/A";
        sex = "N/A";
        age = 0;
    }

    Employee(String firstNaame, String lastName, String title,
             String address, String sex, int age) {

        this.firstNaame = firstNaame;
        this.lastName = lastName;
        this.title = title;
        this.address = address;
        this.sex = sex;
        this.age = age;

    }

}
