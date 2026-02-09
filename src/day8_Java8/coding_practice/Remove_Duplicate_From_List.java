package day8_Java8.coding_practice;

import java.util.List;
import java.util.stream.Collectors;

public class Remove_Duplicate_From_List {
    public static void main(String[] args) {

        List<Integer> l5=List.of(1,2,3,4,5,6,7,8,9,10,1,2,3,4,5);

//        Remove the duplicate from the list and print the unique elements

//        l5.stream().distinct().forEach(System.out::println);

        l5.stream().distinct().collect(Collectors.toList());


//        Find all even number

        l5.stream().filter(n->n%2==0).forEach(i-> System.out.print(i+" "));





    }
}
