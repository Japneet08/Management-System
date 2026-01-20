package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Keeps running forever
 * Accepts real-time user input
 * Only exits when user presses 8
 * No hardcoding
 * interactive
 */

public class Main2 {

    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);

        List<Teacher> teacherList= new ArrayList<>();
        List<Student> studentList= new ArrayList<>();
        School school = new School(teacherList, studentList);
        while(true){
            System.out.println("\n===== SCHOOL MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Teacher");
            System.out.println("2. Add Student");
            System.out.println("3. View All Teachers");
            System.out.println("4. View All Students");
            System.out.println("5. View a Student");
            System.out.println("6. View a Teacher");
            System.out.println("7. Student Pay Fees");
            System.out.println("8. Pay Teacher Salary");
            System.out.println("9. Show Financial Report");
            System.out.println("10. Exit\n\n");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice){
                case 1->{
                    System.out.println("Enter Teacher Id");
                    int id= Integer.parseInt(sc.nextLine());

                    System.out.println("Enter Teacher Name");
                    String name= sc.nextLine();
                    System.out.println("Enter Teacher Salary");
                    int salary= Integer.parseInt(sc.nextLine());
                    Teacher teacher= new Teacher(id,name,salary);
                    school.addTeachers(teacher);
                    System.out.println("Teacher created successfully");

                }

                case 2->{
                    System.out.println("Enter Student Id");
                    int id = Integer.parseInt(sc.nextLine());
                    System.out.println("Enter Student Name");
                    String name= sc.nextLine();
                    System.out.println("Enter Student Grade");
                    int grade= Integer.parseInt(sc.nextLine());
                    Student student= new Student(id,name,grade);
                    school.addStudent(student);
                    System.out.println("Teacher created successfully");
                }
                case 3->{
                    System.out.println("\n---Teachers List---");
                    for(Teacher t: school.getTeachers()){
                        System.out.println(t);
                    }

                }
                case 4 -> {
                    System.out.println("\n--- Students List ---");
                    for (Student s : school.getStudents()) {
                        System.out.println(s);
                    }
                }

                case 5 ->{
                    System.out.println("Enter the student Id to view: " );
                    int id= Integer.parseInt(sc.nextLine());

                    Student found=null;
                    for(Student s:school.getStudents()){
                        if(s.getId()==id){
                            found=s;
                            break;
                        }

                    }
                    if(found!=null){
                        System.out.println(found);
                    }else {
                        System.out.println("Student not Found");
                    }
                }

                case 6->{
                    System.out.println("Enter the Teacher Id to view: ");
                    int id= Integer.parseInt(sc.nextLine());
                    Teacher found= null;
                    for(Teacher t: school.getTeachers()){
                        if(t.getId()==id){
                            found=t;
                            break;
                        }
                    }
                    if(found!=null){
                        System.out.println(found);
                    }else{
                        System.out.println("Teacher not Found");
                    }


                }



                case 7->{
                    System.out.println("Enter the student Id to pay fees : " );
                    int id= Integer.parseInt(sc.nextLine());

                    System.out.println("Enter the amount : ");
                    int amount = Integer.parseInt(sc.nextLine());

                    Student found=null;
                    for(Student s:school.getStudents()){
                        if(s.getId()==id){
                            found=s;
                            break;
                        }

                    }
                    if(found!=null){
                        found.payFees(amount,school);
                        System.out.println("Fees paid successfully");
                    }else{
                        System.out.println("Student not Found");
                    }
                }



                case 8->{
                    System.out.println("Enter the Teacher Id to pay Salary: ");
                    int id= Integer.parseInt(sc.nextLine());
                    Teacher found= null;
                    for(Teacher t: school.getTeachers()){
                        if(t.getId()==id){
                            found=t;
                            break;
                        }
                    }
                    if(found!=null){
                        school.payTeacherSalary(found);
                        System.out.println("Salary paid successfully");
                    }else{
                        System.out.println("Teacher not Found");
                    }


                }

                case 9->{
                    school.showFinancialStatus();
                }
                case 10->{
                    System.out.println("Exiting the program");
                    return; // Ends program
                }

                default-> System.out.println("Invalid Choice! Try Again");


            }
        }

    }
}
