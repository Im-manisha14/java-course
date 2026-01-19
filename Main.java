class Person {
    String firstname;
    String lastname;

    Person(String firstname, String lastname) {
        this.firstname = firstname;
        this.lastname = lastname;
    }
}

class Student extends Person {
    double cgpa;

    Student(String firstname, String lastname, double cgpa) {
        super(firstname, lastname);
        this.cgpa = cgpa;
    }

    void display() {
        System.out.println(firstname + " " + lastname + " " + cgpa);
    }
}
class Employee extends Person{
    double salary;

    Employee(String firstname,String lastname,double salary){
        super(firstname,lastname);
        this.salary=salary;
    }

    void show(){
        System.out.println(firstname+ " "+ lastname+ " " + salary);
    }
}
public class Main {
    public static void main(String[] args) {
        Student student = new Student("Manisha", "Devi", 9.64);
        student.display();
        Employee employee=new Employee("Manisha","Sivakumar",10000000);
        employee.show();
    }
}


 

