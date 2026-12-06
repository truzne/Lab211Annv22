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

    public void setName(String name) {
        this.name = name;
    }

    public String getClasses() {
        return classes;
    }

    public void setClasses(String classes) {
        this.classes = classes;
    }

    public double getMaths() {
        return maths;
    }

    public void setMaths(double maths) {
        this.maths = maths;
    }

    public double getChemistry() {
        return chemistry;
    }

    public void setChemistry(double chemistry) {
        this.chemistry = chemistry;
    }

    public double getPhysics() {
        return physics;
    }

    public void setPhysics(double physics) {
        this.physics = physics;
    }
}
