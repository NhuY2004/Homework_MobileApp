package com.example.classeg;

public class Student {
    private String name;
    private int mark;
    private int age;

    public Student(String name, int mark, int age) {
        this.name = name;
        this.mark = mark;
        this.age = age;
    }

    public String getName() { return name; }

    public int getMark() { return mark; }
    public void setMark(int m) { mark = m; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
}