package dto;

/**
 * DTO chieu VE (Response): mang thong tin mot hoc sinh DA XEP LOAI tu Service
 * ve Controller, roi Controller gui sang View de hien thi.
 * Trach nhiem duy nhat (SRP): chua du lieu "san sang hien thi". Chi doc (immutable),
 * khong tu dinh dang chuoi in ra - viec do thuoc ve View.
 */
public class StudentResponseDTO {

    // Ten hoc sinh
    private final String name;
    // Ten lop
    private final String classes;
    // Diem trung binh (Service da tinh)
    private final double average;
    // Loai hoc sinh A/B/C/D (Service da xep)
    private final String type;

    /**
     * Constructor day du tham so - Service tao doi tuong nay sau khi xep loai.
     *
     * @param name    ten hoc sinh
     * @param classes ten lop
     * @param average diem trung binh
     * @param type    loai hoc sinh
     */
    public StudentResponseDTO(String name, String classes, double average, String type) {
        this.name = name;
        this.classes = classes;
        this.average = average;
        this.type = type;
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
