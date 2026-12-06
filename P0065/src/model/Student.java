package model;

import constants.StudentType;

/**
 * Entity hoc sinh: ten, lop, diem 3 mon, diem trung binh va loai.
 * Hai truong average va type chi co gia tri sau khi xep loai.
 */
public class Student {

    private String name;
    private String classes;
    private double maths;
    private double chemistry;
    private double physics;
    private double average;
    private StudentType type;

    // Tao hoc sinh tu du lieu nhap; average va type de trong cho den khi xep loai
    public Student(String initialName, String initialClasses, double initialMaths,
            double initialChemistry, double initialPhysics) {
        this.name = initialName;
        this.classes = initialClasses;
        this.maths = initialMaths;
        this.chemistry = initialChemistry;
        this.physics = initialPhysics;
    }

    // Lay ten hoc sinh
    public String getName() {
        return name;
    }

    // Lay ten lop
    public String getClasses() {
        return classes;
    }

    // Lay diem Toan
    public double getMaths() {
        return maths;
    }

    // Lay diem Hoa
    public double getChemistry() {
        return chemistry;
    }

    // Lay diem Ly
    public double getPhysics() {
        return physics;
    }

    // Lay diem trung binh
    public double getAverage() {
        return average;
    }

    // Gan diem trung binh
    public void setAverage(double newAverage) {
        this.average = newAverage;
    }

    // Lay loai hoc sinh
    public StudentType getType() {
        return type;
    }

    // Gan loai hoc sinh
    public void setType(StudentType newType) {
        this.type = newType;
    }
}
