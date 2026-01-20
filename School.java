package org.example;

import java.util.List;

// no fixed size of teacher
// we don't know what is the exact no of students
// using an array list
public class School {

    private List<Teacher> teachers;
    private List<Student> students;
    private static int totalMoneyEarned;
    private static int totalMoneySpent;

    public School(List<Teacher> teachers, List<Student> students) {
        this.teachers = teachers;
        this.students = students;
        this.totalMoneyEarned = 0;
        this.totalMoneySpent = 0;
    }

    public List<Teacher> getTeachers() {
        return teachers;
    }

    public void addTeachers(Teacher teacher) {
        teachers.add(teacher);
    }

    public List<Student> getStudents() {
        return students;
    }

    public void addStudent(Student student) {
        students.add(student);

    }

    public int getTotalMoneyEarned() {
        return totalMoneyEarned;
    }


    public static void updateTotalMoneyEarned(int moneyEarned) {
        totalMoneyEarned += moneyEarned;

    }

    public int getTotalMoneySpent() {
        return totalMoneySpent;
    }

    // salary given by school to teacher
    public static void updateTotalMoneySpent(int moneySpent) {
        totalMoneyEarned -= moneySpent;
    }
// get the financial report of the school
        public void showFinancialStatus () {
            System.out.println("------Financial Report of School------");
            System.out.println("Total amount Earned : " + this.getTotalMoneyEarned());
            System.out.println("Total amount Spent : " + this.getTotalMoneySpent());
            System.out.println("Current Balance : " + (this.getTotalMoneyEarned()-this.getTotalMoneySpent()));


        }
        public void payTeacherSalary(Teacher teacher){
            int salary=teacher.getSalary();
            teacher.receiveSalary(salary);
            School.totalMoneySpent+=salary;
        }

}