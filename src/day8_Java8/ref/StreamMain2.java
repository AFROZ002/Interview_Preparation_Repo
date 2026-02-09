package day8_Java8.ref;

import java.util.List;

public class StreamMain2 {
    public static void main(String[] args) {
        List<Integer>l5=List.of(2,4,50,21,49,39,49,59,50,69,75,78,88,99,100);



//        First method to print all elements
        l5.stream().forEach(e -> System.out.print(e+" "));
        System.out.println();



//        Second method to print all elements
        l5.stream().forEach(System.out::println);
    }
}
