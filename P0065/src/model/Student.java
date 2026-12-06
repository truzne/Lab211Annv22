package model;

import constants.StudentType;

/**
 * Entity hoc sinh: ten, lop, diem 3 mon, diem trung binh va loai.
 * Hai truong average va type chi co gia tri sau khi xep loai.
 */
public class Student {

    // Ten hoc sinh
    private String name;

    // Ten lop
    private String classes;

    // Diem Toan
    private double maths;

    // Diem Hoa
    private double chemistry;

    // Diem Ly
    private double physics;

    // Diem trung binh (gan sau khi xep loai)
    private double average;

    // Loai hoc sinh (gan sau khi xep loai)
    private StudentType type;

    /**
     * Tao hoc sinh tu du lieu nhap; average va type de trong cho den khi xep loai.
     *
     * @param initialName      ten hoc sinh
     * @param initialClasses   ten lop
     * @param initialMaths     diem Toan
     * @param initialChemistry diem Hoa
     * @param initialPhysics   diem Ly
     */
    public Student(String initialName, String initialClasses, double initialMaths,
            double initialChemistry, double initialPhysics) {
        this.name = initialName;
        this.classes = initialClasses;
        this.maths = initialMaths;
        this.chemistry = initialChemistry;
        this.physics = initialPhysics;
    }

    /**
     * Lay ten hoc sinh.
     *
     * @return ten hoc sinh
     */
    public String getName() {
        return name;
    }

    /**
     * Lay ten lop.
     *
     * @return ten lop
     */
    public String getClasses() {
        return classes;
    }

    /**
     * Lay diem Toan.
     *
     * @return diem Toan
     */
    public double getMaths() {
        return maths;
    }

    /**
     * Lay diem Hoa.
     *
     * @return diem Hoa
     */
    public double getChemistry() {
        return chemistry;
    }

    /**
     * Lay diem Ly.
     *
     * @return diem Ly
     */
    public double getPhysics() {
        return physics;
    }

    /**
     * Lay diem trung binh.
     *
     * @return diem trung binh (0 neu chua xep loai)
     */
    public double getAverage() {
        return average;
    }

    /**
     * Gan diem trung binh.
     *
     * @param newAverage diem trung binh da tinh
     */
    public void setAverage(double newAverage) {
        this.average = newAverage;
    }

    /**
     * Lay loai hoc sinh.
     *
     * @return loai A/B/C/D (null neu chua xep loai)
     */
    public StudentType getType() {
        return type;
    }

    /**
     * Gan loai hoc sinh.
     *
     * @param newType loai da xep
     */
    public void setType(StudentType newType) {
        this.type = newType;
    }
}
