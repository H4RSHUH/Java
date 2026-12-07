class Student{
    String name;
    int age;
    int rollNo;

    Student(){}

    Student(String name){
        this(name, 0, 0);
    }

    Student(String name, int age){
        this(name, age, 0);
    }

    Student(String name, int age, int rollNo){
        this.name = name;
        this.age = age;
        this.rollNo = rollNo;
    }

    void display(){
        System.out.println(name + ", " + age + ", " + rollNo);
    }

}


public class ConstructorChaining {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student("Alice");
        Student s3 = new Student("Bob", 20);
        Student s4 = new Student("Charlie", 22, 101);

        s1.display();
        s2.display();
        s3.display();
        s4.display();
    }
}
