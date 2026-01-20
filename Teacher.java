package org.example;
// this class is responsible for keeping a record of teacher
public class Teacher {

    private int id;
    private String name;
    private int salary;
    private int salaryEarned;


    public Teacher(int id, String name, int salary){
        this.id=id;
        this.name=name;
        this.salary=salary;
        this.salaryEarned=0;
    }

    public String getName(){
        return this.name;
    }

    public int getId(){
        return this.id;

    }

    public int getSalary(){
        return this.salary;
    }

    public void setSalary(int salary){
        this.salary=salary;
    }


    public void receiveSalary(int Salary) {
        // add to the salary
        // add the amount to the
        salaryEarned+=Salary;

    }
    @Override
    public String toString(){
        return "Teacher ID - "+ this.id + " | " + "Teacher name - "+ this.name + " | " + "Teacher salary - "+ this.salary;
    }
}
