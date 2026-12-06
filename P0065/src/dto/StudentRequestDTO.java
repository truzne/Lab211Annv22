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

    public String getName() {
        return name;
    }

    public void setName(String newName) {
        this.name = newName;
    }

    public String getClasses() {
        return classes;
    }

    public void setClasses(String newClasses) {
        this.classes = newClasses;
    }

    public double getMaths() {
        return maths;
    }

    public void setMaths(double newMaths) {
        this.maths = newMaths;
    }

    public double getChemistry() {
        return chemistry;
    }

    public void setChemistry(double newChemistry) {
        this.chemistry = newChemistry;
    }

    public double getPhysics() {
        return physics;
    }

    public void setPhysics(double newPhysics) {
        this.physics = newPhysics;
    }
}
