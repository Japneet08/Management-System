package org.example;

// create a school management system to manage student teacher and funds
// Money management system
//        keep  a track of ->
//                students fees-> total fees deposited
//                fees already paid
//                teachers salary

//        school contains ->
//                teachers
//                students
//                total money spent -> teachers salary
//

//         teacher contains ->
//                 teacher id
//                 teacher name
//                 teacher salary
//            student contains->
//                id
//                name
//                grade
//                fees paid
//                total fees
//
//
//
//

import java.util.ArrayList;
import java.util.List;


public class Main {
    public static void main(String[] args) {
    Teacher lizzy= new Teacher(1,"Lizzy",500);
    Teacher mily= new Teacher(2,"Milly",100);
    Teacher rosy= new Teacher(2,"Rosy",400);
        List<Teacher>teacherList= new ArrayList<>();
        teacherList.add(lizzy);
        teacherList.add(mily);
        teacherList.add(rosy);

    Student tamanna=new Student(1,"Tamanna",4);
    Student rakshit=new Student(2,"Rakshit",5);
    Student rabab=new Student(3,"Rabab",4);

    List<Student>studentList=new ArrayList<>();
    studentList.add(tamanna);
    studentList.add(rakshit);
    studentList.add(rabab);

    School gmsss= new School(teacherList,studentList);
    tamanna.payFees(300,gmsss);
    rakshit.payFees(5000,gmsss);
    System.out.println("gmsss has earned "+ gmsss.getTotalMoneyEarned());

    System.out.print("Making gmsss pay salary to teachers");
    lizzy.receiveSalary(lizzy.getSalary());
    System.out.println("gmsss has spent for salary to "+ lizzy.getName()+" and now has "+gmsss.getTotalMoneyEarned());

    System.out.println(tamanna);
    System.out.println(rabab);
    }
    }