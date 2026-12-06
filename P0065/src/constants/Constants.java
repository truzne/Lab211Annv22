package constants;

/**
 * Lop chua cac hang so cau hinh: khoang diem, regex, nguong xep loai.
 * Trach nhiem duy nhat (SRP): tap trung "con so / mau" o mot noi,
 * tranh magic number va magic string rai rac trong code.
 */
public final class Constants {

    /**
     * Constructor private: ngan tao doi tuong vi lop chi chua hang so static.
     */
    private Constants() {
    }

    // ===== Khoang diem hop le (khop thong bao mau cua de: "greater than equal zero", "less than equal ten") =====
    public static final double MIN_MARK = 0;
    public static final double MAX_MARK = 10;

    // ===== Regex validate =====
    // So hop le: 7, 7.5, -1 (khong nhan "5d", "1e1", "NaN" nhu Double.parseDouble)
    public static final String REGEX_NUMBER = "-?\\d+(\\.\\d+)?";

    // ===== Lua chon Yes/No =====
    public static final String YES = "Y";
    public static final String NO = "N";

    // ===== Nguong xep loai theo diem trung binh =====
    // A: diem > 7.5
    public static final double TYPE_A_MIN = 7.5;
    // B: 6 <= diem <= 7.5
    public static final double TYPE_B_MIN = 6.0;
    // C: 4 <= diem < 6, D: diem < 4
    public static final double TYPE_C_MIN = 4.0;
    // Sai so cho phep khi so sanh so thuc (tranh loi lam tron: 5.999999... van la 6)
    public static final double EPSILON = 1e-9;

    // ===== Tinh toan =====
    // So mon hoc dung de tinh diem trung binh (Maths, Chemistry, Physics)
    public static final int SUBJECT_COUNT = 3;
    // He so doi so luong sang phan tram
    public static final double PERCENT = 100;
    // He so lam tron 2 chu so thap phan khi hien thi
    public static final double ROUND_FACTOR = 100;
}
