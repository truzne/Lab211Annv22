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

    public String getName() {
        return name;
    }

    public String getClasses() {
        return classes;
    }

    public double getMaths() {
        return maths;
    }

    public double getChemistry() {
        return chemistry;
    }

    public double getPhysics() {
        return physics;
    }

    public double getAverage() {
        return average;
    }

    public void setAverage(double newAverage) {
        this.average = newAverage;
    }

    public StudentType getType() {
        return type;
    }

    public void setType(StudentType newType) {
        this.type = newType;
    }
}
