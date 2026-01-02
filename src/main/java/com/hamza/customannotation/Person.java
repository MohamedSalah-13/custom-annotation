package com.hamza.customannotation;

public class Person {

    @ColumnData(columnName = "name", title = "Name")
    private String name;
    @ColumnData(columnName = "age", title = "Age")
    private int age;
    @ColumnData(columnName = "gender", title = "Gender")
    private String gender;

    public Person(String name, int age, String gender) {
        this.name = name;
        this.age = age;
        this.gender = gender;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }
}
