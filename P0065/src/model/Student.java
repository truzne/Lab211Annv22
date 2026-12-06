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
    public Student(String name, String classes, double maths,
            double chemistry, double physics) {
        this.name = name;
        this.classes = classes;
        this.maths = maths;
        this.chemistry = chemistry;
        this.physics = physics;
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

    public StudentType getType() {
        return type;
    }

    public void setAverage(double average) {
        this.average = average;
    }

    public void setType(StudentType type) {
        this.type = type;
    }
}
