package com.example.model;

public class PlacedStudent {
    private Integer roll;
    private String name;
    private String address;
    private String degree;
    private Double cgpa;
    private Boolean placed;
    private String company;

    public PlacedStudent() {
    }

    public PlacedStudent(Integer roll, String name, String address, String degree, Double cgpa, Boolean placed, String company) {
        this.roll = roll;
        this.name = name;
        this.address = address;
        this.degree = degree;
        this.cgpa = cgpa;
        this.placed = placed;
        this.company = company;
    }

    public Integer getRoll() {
        return roll;
    }

    public void setRoll(Integer roll) {
        this.roll = roll;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getDegree() {
        return degree;
    }

    public void setDegree(String degree) {
        this.degree = degree;
    }

    public Double getCgpa() {
        return cgpa;
    }

    public void setCgpa(Double cgpa) {
        this.cgpa = cgpa;
    }

    public Boolean getPlaced() {
        return placed;
    }

    public void setPlaced(Boolean placed) {
        this.placed = placed;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    @Override
    public String toString() {
        return "PlacedStudent{" +
                "roll=" + roll +
                ", name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", degree='" + degree + '\'' +
                ", cgpa=" + cgpa +
                ", placed=" + placed +
                ", company='" + company + '\'' +
                '}';
    }
}