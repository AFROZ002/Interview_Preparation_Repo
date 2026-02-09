package day8_Java8.stream_api;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Method_Stream_api {
    public static void main(String[] args) {

        List<String>l5=List.of("Aman","Alam Bhai","Rdx Sir","Mahesh Ganjaswag");

// Filter name start with A

        List<String>l6=l5.stream().filter(e ->e.startsWith("A")).collect(Collectors.toList());

        System.out.println(l6);

        // Using map to square the list element

        List<Integer>l7=List.of(1,2,3,4,5,6,7,8,9);

        List<Integer>l8=l7.stream().map(e ->e*e).collect(Collectors.toList());

        System.out.println(l8);


//       Using of for each loop to print the element

       l5.stream().forEach(e ->{
           System.out.println(e);
       });

       l6.stream().forEach(System.out::println);



//       Sorting the element in the list

        List<Integer>l9=List.of(5,3,8,1,9,2,4,7,6);

        System.out.println("Before Sorting");
        System.out.println(l9);

        List<Integer>l10=l9.stream().sorted().collect(Collectors.toList());


        System.out.println("After Sorting");
        System.out.println(l10);
//        l10.stream().forEach(e ->{
//            System.out.print(e+" ");
//        });



//        Using min and max method

        List<Integer>l11=List.of(12,45,67,23,89,90,34,22,10);

      Integer min=l11.stream().min((a,b)->a.compareTo(b)).get();
        System.out.println("Minimum element is: "+min);

        Integer max=l11.stream().max((a,b)->a.compareTo(b)).get();
        System.out.println("Maximum element is: "+max);


















    }
}
