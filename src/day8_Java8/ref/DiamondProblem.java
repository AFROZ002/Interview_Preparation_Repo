package day8_Java8.ref;

import java.util.stream.Stream;

interface A{
    default  void show(){
        System.out.println("In A");
    }

}
interface  B{
    default  void show(){
        System.out.println("In B");
    }
}
class  c implements  A,B{
    @Override
     public  void show(){
        System.out.println("In C");
       A.super.show();
//        B.super.show();
    }
}
public class DiamondProblem {
    public static void main(String[] args) {
//        c ob1=new c();
//        ob1.show();

        Stream<Integer> s = Stream.of(1,2,3)
                .filter(n -> {
                    System.out.println("Filtering " + n);
                    return n > 1;
                });

        System.out.println("Done");

        s.forEach(System.out::println);




    }
}
