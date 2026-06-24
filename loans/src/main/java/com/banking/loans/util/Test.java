package com.banking.loans.util;

//Write the program to return the unique random number and
// validate if the id is unique wrt the student table
// admissionId column using recursion.

import java.util.*;
import java.util.stream.Collectors;

public class Test {

    public static void main(String[] args) {
//        List<Student> list = Arrays.asList(
//                new Student(
//                        1, "Bikesh", "200"),
//                new Student(2, "Rahul", "100"),
//                new Student(3, "Rahul", "300")
//
//        );

        List<Student> list = List.of(
                new Student(1,"Bikesh","200"),
                new Student(1,"Rahul","2300"),
                new Student(1,"Akash","400"),
                new Student(1,"Mukesh","800")
        );

        Map<String, Optional<Student>> result = list.stream().collect(Collectors.groupingBy
                (Student::getName,
                        Collectors
                                .maxBy(Comparator.comparing(Student::getId))));
//        System.out.println(result);

        Student result1 = list.stream().max(Comparator.comparing(Student::getAdmission)).orElseThrow();
        System.out.println(result1);

    }
}
