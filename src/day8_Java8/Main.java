package day8_Java8;

public class Main {
    public static void main(String[] args) {

/*
        Create a seprate class and implement the interface

*/



//        myInter obj=new myclass();
//        obj.sayHello();

/*

using anonumous class
 */


//        myInter i1=new myInter() {
//            @Override
//            public void sayHello() {
//                System.out.println("Hello from Anonymous Class!");
//            }
//        };
//        myInter i2=new myInter() {
//            @Override
//            public void sayHello() {
//                System.out.println("Hello from Another Anonymous Class!");
//            }
//        };
//
//        i1.sayHello();
//        i2.sayHello();



//        Using Lambda Expression
//
//        myInter i3=() ->
//            System.out.println("Hello from Lambda Expression!");
//
//
//        i3.sayHello();




        SumInter sumInter=(a,b)-> a+b;

        System.out.println(sumInter.sum(4,6));
        System.out.println(sumInter.sum(7,11));





        LengthInter l1=(str)->str.length();
        System.out.println(l1.getLength("HelloWorld"));
        System.out.println(l1.getLength("JavaProgramming"));



    }
}
