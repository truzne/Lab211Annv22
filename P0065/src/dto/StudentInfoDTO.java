package dto;

/**
 * DTO thong tin mot hoc sinh da xep loai, la mot phan tu trong StudentResponseDTO.
 */
public class StudentInfoDTO {

    private final String name;
    private final String classes;
    private final double average;
    private final String type;

    // Tao thong tin hoc sinh da xep loai
    public StudentInfoDTO(String initialName, String initialClasses, double initialAverage,
            String initialType) {
        this.name = initialName;
        this.classes = initialClasses;
        this.average = initialAverage;
        this.type = initialType;
    }

    // Lay ten hoc sinh
    public String getName() {
        return name;
    }

    // Lay ten lop
    public String getClasses() {
        return classes;
    }

    // Lay diem trung binh
    public double getAverage() {
        return average;
    }

    // Lay loai hoc sinh
    public String getType() {
        return type;
    }
}
