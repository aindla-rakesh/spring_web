package com.web.app.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "users_details")
public class Users {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer uid;

    @Column(name = "fname", length = 50, nullable = false)
    private String fname;

    @Column(name = "lname", length = 50)
    private String lname;

    @Column(name = "status")
    private Boolean status;

    @Column(name = "phoneno", length = 15)
    private String phoneNo;

    @Column(name = "address", length = 255)
    private String address;

    // ✅ Constructors
    public Users() {
    }

    public Users(String fname, String lname, Boolean status, String phoneNo, String address) {
        this.fname = fname;
        this.lname = lname;
        this.status = status;
        this.phoneNo = phoneNo;
        this.address = address;
    }

    // ✅ Getters and Setters
    public Integer getUid() {
        return uid;
    }

    public void setUid(Integer uid) {
        this.uid = uid;
    }

    public String getFname() {
        return fname;
    }

    public void setFname(String fname) {
        this.fname = fname;
    }

    public String getLname() {
        return lname;
    }

    public void setLname(String lname) {
        this.lname = lname;
    }

    public Boolean getStatus() {
        return status;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}