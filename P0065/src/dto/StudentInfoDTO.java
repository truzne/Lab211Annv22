package dto;

/**
 * DTO thong tin mot hoc sinh da xep loai, la mot phan tu trong StudentResponseDTO.
 */
public class StudentInfoDTO {

    // Ten hoc sinh
    private final String name;

    // Ten lop
    private final String classes;

    // Diem trung binh
    private final double average;

    // Loai hoc sinh A/B/C/D
    private final String type;

    /**
     * Tao thong tin hoc sinh da xep loai.
     *
     * @param initialName    ten hoc sinh
     * @param initialClasses ten lop
     * @param initialAverage diem trung binh
     * @param initialType    loai hoc sinh
     */
    public StudentInfoDTO(String initialName, String initialClasses, double initialAverage,
            String initialType) {
        this.name = initialName;
        this.classes = initialClasses;
        this.average = initialAverage;
        this.type = initialType;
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
     * Lay diem trung binh.
     *
     * @return diem trung binh
     */
    public double getAverage() {
        return average;
    }

    /**
     * Lay loai hoc sinh.
     *
     * @return loai A/B/C/D
     */
    public String getType() {
        return type;
    }
}
