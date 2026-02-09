package day8_Java8.generics;

import java.util.ArrayList;
import java.util.List;

public class Demo {
    public static void main(String[] args) {

        List<String>l5=new ArrayList<>();
        l5.add("Java");
        l5.add("Python");

        List anotherList=new ArrayList<>();
        anotherList.add(100);
        anotherList.add("Java");
        anotherList.add("Alam Bhai");
    }
}
