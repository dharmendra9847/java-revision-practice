package com.stack.example;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Stack;

public class StackDemo {

    static void main(String[] args) {

        Stack<Integer> stack = new Stack<>();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
        stack.push(5);

        System.out.println(stack.pop()); // removed : 5
        System.out.println(stack.peek()); // 4
        System.out.println(stack.empty()); // false
        System.out.println(stack.search(3)); // index : 2
        System.out.println(stack.size()); // 4

        System.out.println(stack.remove(0));

        for (int nums : stack) {
            System.out.print(nums + " ");
        }

        // LinkedList as Stack
        LinkedList<Integer> list = new LinkedList<>();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);
        list.addLast(40);
        list.addLast(50);

        list.getFirst();
        list.getLast();
        list.pop();
        list.peek();
        list.removeLast();
        list.isEmpty();
        System.out.println(list.size());

        list.addFirst(11);
        list.addFirst(22);
        list.addFirst(33);
        list.addFirst(44);
        list.addFirst(55);

        for (Integer nums : list) {
            System.out.print(nums + " ");
        }

        // ArrayList as Stack
        ArrayList<Integer> list2 = new ArrayList<Integer>();
        list2.add(100); // push
        list2.add(200);
        list2.add(300);
        list2.add(400);
        list2.add(500);
        list2.get(list2.size() - 1); // peek
        list2.remove(list2.size() - 1); // pop

        for (Integer nums : list2) {
            System.out.print(nums + " ");
        }
        list2.clear();

    }
}
