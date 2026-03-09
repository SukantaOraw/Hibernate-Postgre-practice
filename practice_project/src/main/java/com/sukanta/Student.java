package com.sukanta;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "students")
// force capital letters in table name (above)
public class Student {
    
    @Id
    @Column(name="sid")
    private Integer sId;
    @Column(name = "sname")
    private String sName;
    @Column(name = "sdept")
    private String sDept;

    @OneToOne
    @JoinColumn(name = "laptop")
    private Laptop laptop;

    public Laptop getLaptop() {
        return laptop;
    }
    public void setLaptop(Laptop laptop) {
        this.laptop = laptop;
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
        return "Student [sId=" + sId + ", sName=" + sName + ", sDept=" + sDept + ", laptop=" + laptop + "]";
    }

}
