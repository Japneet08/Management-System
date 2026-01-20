package org.example;
// class is responsible for keeping the track of the student -> fees, name, grade,paid
public class Student {
    private int id;
    private String name;
    private int grade;
    private int feesPaid;
    private int feesTotal;

// constuctor is used to create a new object

    public Student(int id, String name, int grade) {
        // create a new student object by initializing the values
        // id -> unique
        // fee for every student has to be $30,000
        // fee paid initally has to be 0

        this.id = id;
        this.name = name;
        this.grade = grade;
        this.feesPaid = 0;
        this.feesTotal = 30000;
    }

    // We are not going to alter a students Name and id
// setters should always be void and getters should always be returning a datatype
    public void setgrade(int grade) {
        this.grade = grade;
    }
    // add the fees to the fees paid
    // the school is going to recieve the funds;


    public void payFees(int fees, School school){
        if(fees+feesPaid>feesTotal){
            System.out.println("Cannot pay more that total fees! Please Pay "+ getRemainingFees() + " only");
            return;
        }
        else {
            feesPaid += fees;
            school.updateTotalMoneyEarned(fees);
        }

    }

    public int getId(){
        return this.id;
    }

    public String getName(){
        return this.name;
    }

    public int getGrade(){
        return this.grade;
    }
    public int getFeesPaid(){
        return this.feesPaid;
    }

    public int getFeesTotal(){
        return this.feesTotal;
    }

    public int getRemainingFees(){
        return feesTotal-feesPaid;
    }

    @Override
    public String toString(){
        return "Student  Name : "+ this.getName()+ " | Roll No: " + this.id + "|  paid : "+ this.feesPaid + " | remaining fees to pay : "+ this.getRemainingFees();
    }
}