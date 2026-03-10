package com.sukanta;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
// import jakarta.persistence.JoinColumn;
// import jakarta.persistence.OneToMany;
// import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "students")
// force capital letters in table name (above)
public class Student {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="sid")
    private Integer sId;
    @Column(name = "sname")
    private String sName;
    @Column(name = "sdept")
    private String sDept;

    // 9.many-to-many mapping (Owning Side)
    @ManyToMany
    @JoinTable(
        name = "student_laptop",
        joinColumns = @JoinColumn(name = "sid"),
        inverseJoinColumns = @JoinColumn(name = "lid")                
    )
    private List<Laptop> laptops = new ArrayList<>();

    // HELPER METHOD
    public void addLaptop(Laptop laptop) {
        laptops.add(laptop);
        laptop.getStudents().add(this);
    }

    // HELPER METHOD
    public void removeLaptop(Laptop laptop) {
        laptops.remove(laptop);
        laptop.getStudents().remove(this);
    }

    public Integer getsId() {
        return sId;
    }
    public void setsId(Integer sId) {
        this.sId = sId;
    }
    public String getsName() {
        return sName;
    }
    public void setsName(String sName) {
        this.sName = sName;
    }
    public String getsDept() {
        return sDept;
    }

    public void setsDept(String sDept) {
        this.sDept = sDept;
    }

    @Override
    public String toString() {
        return "Student [sId=" + sId + ", sName=" + sName + ", sDept=" + sDept + ", laptops=" + laptops + "]";
    }

    public List<Laptop> getLaptops() {
        return laptops;
    }
    public void setLaptops(List<Laptop> laptops) {
        this.laptops = laptops;
    }

}
