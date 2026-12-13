package constants;

/**
 * Chua cac hang so cau hinh: khoang diem, regex, nguong xep loai.
 */
public final class Constants {

    // Ngan tao doi tuong vi lop chi chua hang so static
    private Constants() {
    }

    // Khoang diem hop le (theo thong bao mau cua de: "zero" va "ten")
    public static final double MIN_MARK = 0;
    public static final double MAX_MARK = 10;

    // So hop le: 7, 7.5, -1 (khong nhan "5d", "1e1", "NaN" nhu Double.parseDouble)
    public static final String REGEX_NUMBER = "-?\\d+(\\.\\d+)?";

    // Lua chon Yes/No
    public static final String YES = "Y";
    public static final String NO = "N";

        // Lua chon menu
    public static final int MENU_ADD = 1;
    public static final int MENU_DISPLAY = 2;
    public static final int MENU_EXIT = 3;

    // Regex lua chon menu: chi nhan 1, 2 hoac 3
    public static final String REGEX_MENU = "[1-3]";

    // Nguong xep loai theo diem trung binh: A > 7.5; 6 <= B <= 7.5; 4 <= C < 6; D < 4
    public static final double TYPE_A_MIN = 7.5;
    public static final double TYPE_B_MIN = 6.0;
    public static final double TYPE_C_MIN = 4.0;

    // Sai so cho phep khi so sanh so thuc (5.999999... van tinh la 6)
    public static final double EPSILON = 1e-9;

    // So mon hoc dung de tinh diem trung binh
    public static final int SUBJECT_COUNT = 3;

    // He so doi sang phan tram
    public static final double PERCENT = 100;

    // He so lam tron 2 chu so thap phan khi in
    public static final double ROUND_FACTOR = 100;
}
