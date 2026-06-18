package com.vector.example.methodsofvector;

import java.util.Vector;

public class MethodsOfVector {

    static void main(String[] args) {

        Vector<Integer> vectorDemo = new Vector<>();
        vectorDemo.add(1);
        vectorDemo.add(2);
        vectorDemo.add(3);
        vectorDemo.add(4);
        vectorDemo.add(5);
        vectorDemo.add(6);

        vectorDemo.set(2, 8);
//        for (int i = 0; i < vectorDemo.size(); i++) {
//            System.out.print(vectorDemo.get(i) + "  ");
//        }

        if (vectorDemo.contains(2)) {
            vectorDemo.remove(2);
        }

        for (int nums :  vectorDemo) {
            System.out.print(nums + "  ");
        }

        Vector<Integer> vectorDemo2 = new Vector<>();
        vectorDemo2.add(2);
        vectorDemo2.add(3);
        vectorDemo2.add(4);
        vectorDemo2.add(5);
        vectorDemo2.add(6);


        if (vectorDemo2.isEmpty()) {
            vectorDemo2.add(35);
        }
        System.out.println("\n" + vectorDemo2);
        System.out.println("Element Of index : " + vectorDemo2.get(4));

        vectorDemo2.remove(3);
        System.out.println("\n" + vectorDemo2);

        vectorDemo2.clear();
        System.out.println("\n" + vectorDemo2);
    }
}
