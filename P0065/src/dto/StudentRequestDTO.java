package dto;

/**
 * DTO chieu DI: du lieu mot hoc sinh nguoi dung nhap (Main -> Controller -> Service).
 */
public class StudentRequestDTO {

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

    /**
     * Tao DTO rong (chuan JavaBean).
     */
    public StudentRequestDTO() {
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
     * Gan ten hoc sinh.
     *
     * @param newName ten hoc sinh moi
     */
    public void setName(String newName) {
        this.name = newName;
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
     * Gan ten lop.
     *
     * @param newClasses ten lop moi
     */
    public void setClasses(String newClasses) {
        this.classes = newClasses;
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
     * Gan diem Toan.
     *
     * @param newMaths diem Toan moi
     */
    public void setMaths(double newMaths) {
        this.maths = newMaths;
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
     * Gan diem Hoa.
     *
     * @param newChemistry diem Hoa moi
     */
    public void setChemistry(double newChemistry) {
        this.chemistry = newChemistry;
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
     * Gan diem Ly.
     *
     * @param newPhysics diem Ly moi
     */
    public void setPhysics(double newPhysics) {
        this.physics = newPhysics;
    }
}
