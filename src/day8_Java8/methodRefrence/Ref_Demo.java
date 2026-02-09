package day8_Java8.methodRefrence;

public class Ref_Demo {
    public static void main(String[] args) {

        System.out.println("Learning Method Reference in Java 8");


//        provide the impplementation of  WorkInter

//        WorkInter w=()->{
//            System.out.println("Doing Task using Lambda Expression");
//        };
//        w.doTask();

//        Using Method Reference
//        statis method reference

//
//        WorkInter w2=Stuff :: doStuff;
//        w2.doTask();



    Runnable r1=Stuff :: threadTask;

    Thread t1=new Thread(r1);
    t1.start();



//        Refreing a non static method

        Stuff s=new Stuff();
     Runnable r2=s::printHundred;

     Thread t2=new Thread(r2);
     t2.start();

    }
}
