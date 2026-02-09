package day8_Java8.build_in_Funational_Interface;

import java.util.function.Predicate;

public class Predicate1 {
    public static void main(String[] args) {
        Predicate<Integer> isEven= n ->n%2==0;
        System.out.println(isEven.test(5));
        System.out.println(isEven.test(4));

    }
}
