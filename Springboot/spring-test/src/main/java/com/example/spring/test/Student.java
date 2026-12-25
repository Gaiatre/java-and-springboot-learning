package com.example.spring.test;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


//public class Student {

    // private String name;
    // private int age;

    // public String getName() {
    //     return name;
    // }

    // public void setName(String name) {
    //     this.name = name;
    // }

    // public int getAge() {
    //     return age;
    // }

    // public void setAge(int age) {
    //     this.age = age;
    // } this part was used to try out requestbody annotation
//}
@Entity//i want JPA to understand that this jva class represents a database tabl i.e treat this java class as something that should be stored in a database
@Table(name = "students")
public class Student {
    @Id//ur telling jpa hey this is the primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY)//We tell Hibernate how the ID should be generated automatically
    private Integer id;//until a student is inserted it shows id as null, int cant store null, Integer can
    private String name;
    private int age;

    public Student() {
     }

    public Student(Integer id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
    public void setId(Integer id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override//cuz we're redefining tostring so need override
    public String toString() {
        return "Student{id=" + id +
               ", name='" + name + '\'' +
               ", age=" + age + '}';
    }
}