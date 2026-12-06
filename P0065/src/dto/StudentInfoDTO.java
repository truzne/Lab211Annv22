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
    public StudentInfoDTO(String name, String classes, double average,
            String type) {
        this.name = name;
        this.classes = classes;
        this.average = average;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public String getClasses() {
        return classes;
    }

    public double getAverage() {
        return average;
    }

    public String getType() {
        return type;
    }
}
