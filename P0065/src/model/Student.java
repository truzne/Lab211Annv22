package model;

import constants.StudentType;

/**
 * Entity (thuc the) hoc sinh: ten, lop, diem 3 mon, diem trung binh, loai.
 * Trach nhiem duy nhat (SRP): giu trang thai cua mot hoc sinh.
 * Hai truong average va type chi co gia tri sau khi MarkCalculation xep loai.
 * Khong validate, khong in ra man hinh, khong chua logic nghiep vu.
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
    // Loai hoc sinh A/B/C/D (gan sau khi xep loai)
    private StudentType type;

    /**
     * Constructor nhan thong tin nhap vao; average va type de trong cho den khi xep loai.
     *
     * @param name      ten hoc sinh
     * @param classes   ten lop
     * @param maths     diem Toan
     * @param chemistry diem Hoa
     * @param physics   diem Ly
     */
    public Student(String name, String classes, double maths, double chemistry, double physics) {
        this.name = name;
        this.classes = classes;
        this.maths = maths;
        this.chemistry = chemistry;
        this.physics = physics;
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
     * @param average diem trung binh da tinh
     */
    public void setAverage(double average) {
        this.average = average;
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
     * @param type loai da xep
     */
    public void setType(StudentType type) {
        this.type = type;
    }
}
