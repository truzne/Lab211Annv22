package dto;

/**
 * DTO chieu DI (Request): mang du lieu nguoi dung nhap cho mot hoc sinh
 * tu Main sang Controller, roi Controller chuyen xuong Service.
 * Trach nhiem duy nhat (SRP): dong goi du lieu dau vao da duoc validate dinh dang.
 */
public class StudentRequestDTO {

    // Ten hoc sinh nguoi dung nhap
    private String name;
    // Ten lop nguoi dung nhap
    private String classes;
    // Diem Toan nguoi dung nhap
    private double maths;
    // Diem Hoa nguoi dung nhap
    private double chemistry;
    // Diem Ly nguoi dung nhap
    private double physics;

    /**
     * Constructor khong tham so (chuan JavaBean).
     */
    public StudentRequestDTO() {
    }

    /**
     * Constructor day du tham so.
     *
     * @param name      ten hoc sinh
     * @param classes   ten lop
     * @param maths     diem Toan
     * @param chemistry diem Hoa
     * @param physics   diem Ly
     */
    public StudentRequestDTO(String name, String classes, double maths, double chemistry,
            double physics) {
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
     * Gan ten hoc sinh.
     *
     * @param name ten hoc sinh
     */
    public void setName(String name) {
        this.name = name;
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
     * @param classes ten lop
     */
    public void setClasses(String classes) {
        this.classes = classes;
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
     * @param maths diem Toan
     */
    public void setMaths(double maths) {
        this.maths = maths;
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
     * @param chemistry diem Hoa
     */
    public void setChemistry(double chemistry) {
        this.chemistry = chemistry;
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
     * @param physics diem Ly
     */
    public void setPhysics(double physics) {
        this.physics = physics;
    }
}
