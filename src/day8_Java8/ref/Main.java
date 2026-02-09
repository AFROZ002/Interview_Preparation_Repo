 package day8_Java8.ref;

public class Main {
    public static void main(String[] args) {
        System.out.println("Using Constructor Reference");


//        constrctor reference

//        Provider provider=()->{
//            return new Student();
//        };

        Provider provider=Student::new;


        Student student=provider.getStudent();
        student.display();

    }
}
