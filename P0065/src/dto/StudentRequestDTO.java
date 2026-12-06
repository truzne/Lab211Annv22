package dto;

/**
 * DTO chieu DI: du lieu mot hoc sinh nguoi dung nhap (Main -> Controller -> Service).
 */
public class StudentRequestDTO {

    private String name;
    private String classes;
    private double maths;
    private double chemistry;
    private double physics;

    // Tao DTO rong (chuan JavaBean)
    public StudentRequestDTO() {
    }

    // Lay ten hoc sinh
    public String getName() {
        return name;
    }

    // Gan ten hoc sinh
    public void setName(String newName) {
        this.name = newName;
    }

    // Lay ten lop
    public String getClasses() {
        return classes;
    }

    // Gan ten lop
    public void setClasses(String newClasses) {
        this.classes = newClasses;
    }

    // Lay diem Toan
    public double getMaths() {
        return maths;
    }

    // Gan diem Toan
    public void setMaths(double newMaths) {
        this.maths = newMaths;
    }

    // Lay diem Hoa
    public double getChemistry() {
        return chemistry;
    }

    // Gan diem Hoa
    public void setChemistry(double newChemistry) {
        this.chemistry = newChemistry;
    }

    // Lay diem Ly
    public double getPhysics() {
        return physics;
    }

    // Gan diem Ly
    public void setPhysics(double newPhysics) {
        this.physics = newPhysics;
    }
}
