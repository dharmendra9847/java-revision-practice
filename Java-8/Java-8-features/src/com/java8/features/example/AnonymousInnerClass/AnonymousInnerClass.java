package com.java8.features.example.AnonymousInnerClass;

public class AnonymousInnerClass {

    static void main(String[] args) {

        Employee employee = new Employee() {

            @Override
            public String getName() {
                return "Deepak";
            }

            @Override
            public String getDesignation() {
                return "Software Engineer";
            }

            @Override
            public Integer getSalary() {
                return 1000;
            }
        };

        System.out.println(employee.getName());
        System.out.println(employee.getDesignation());
        System.out.println(employee.getSalary());
    }
}
