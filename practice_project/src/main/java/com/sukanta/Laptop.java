package com.sukanta;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
// import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
// import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "laptop")
public class Laptop {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int lid;
    private String name;
    private String model;
    private int ram;

    // 9.many-to-many mapping
    @ManyToMany(mappedBy = "laptops")
    private List<Student> students = new ArrayList<>();

    public int getLid() {
        return lid;
    }
    public void setLid(int lid) {
        this.lid = lid;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getModel() {
        return model;
    }
    public void setModel(String model) {
        this.model = model;
    }
    
    public int getRam() {
        return ram;
    }
    public void setRam(int ram) {
        this.ram = ram;
    }

    @Override
    public String toString() {
        return "Laptop [lid=" + lid + ", name=" + name + ", model=" + model + ", ram=" + ram + ", students=" + students
                + "]";
    }

    public List<Student> getStudents() {
        return students;
    }
    public void setStudents(List<Student> student) {
        this.students = student;
    }
}
