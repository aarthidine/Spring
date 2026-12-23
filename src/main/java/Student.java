package org.example ;
public class Student {
    private Pen pen;


    public Pen getPen() {
        return pen;
    }

    public void setPen(Pen pen) {
        this.pen = pen;
    }

    public int getRollno() {
        return rollno;
    }

    public void setRollno(int rollno) {
        this.rollno = rollno;
    }

    private int age;
    private int rollno;


    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Student() {
        System.out.println("student ids created");
    }

    public void Studentshow() {
        System.out.println("show method ");


    }
    public void Writeexam(){
     pen.write();
    }
}
