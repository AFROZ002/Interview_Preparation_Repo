package day8_Java8.ref;

import java.util.Optional;

public class OptionalExample {
    public static void main(String[] args) {

//        String str="Java is my favourite language";

        String str=null;

        Optional<String>op1=Optional.ofNullable(str);

        System.out.println(op1.isPresent());

//        System.out.println(op1.get());

        System.out.println(op1.orElse("There is no value of this object"));

    }
}
