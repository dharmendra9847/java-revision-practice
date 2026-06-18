package com.collectionframework.list;

import java.util.ArrayList;
import java.util.List;

public class ListDemo {
   static void main() {
       List<String> users = new ArrayList<>();
       users.add("Alice");
       users.add("Bob");
       users.add("Carlie");
       users.add("David");
       users.add("Emil");
       users.add("Fred");
       users.add("George");
       users.add("Harry");
       users.add("Henry"); // --> Duplicates
       users.add("Ivan");
       users.add("Jack");
       users.add("Kevin");
       users.add("Lucy");
       users.add("Mary");
       users.add("Nicole");
       users.add("Peter");
       users.add("Rick");
       users.add("Henry"); // --> Duplicates
       users.add(String.valueOf(1));
//       users.add(2000);

       System.out.println("All users are: " + users);

//       for (Object user : users) {
//           System.out.println(user);
//       }

       System.out.println("\n=== ALL USERS ===");
       for (String user : users) {
           System.out.println(user);
       }


       // CUSTOM LIST or LIST OF OBJECT
       Car car1 = new Car("Toyota");
       Car car2 = new Car("Ford");

       List<Car> carList = new ArrayList<>();
       carList.add(car1);
       carList.add(car2);

       System.out.println("\n=== ALL CARS ===");
       for (Car car : carList) {
           System.out.println(car.brand);
       }
   }
}
