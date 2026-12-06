package constants;

/**
 * Lop chua cac hang so cau hinh: so lua chon menu, regex, gioi han so luong.
 * Trach nhiem duy nhat (SRP): tap trung "con so / mau" o mot noi,
 * tranh magic number va magic string rai rac trong code.
 */
public final class Constants {

    /**
     * Constructor private: ngan tao doi tuong vi lop chi chua hang so static.
     */
    private Constants() {
    }

    // ===== Lua chon menu =====
    public static final int MENU_INPUT = 1;
    public static final int MENU_DISPLAY_RECENT = 2;
    public static final int MENU_SEARCH = 3;
    public static final int MENU_SORT = 4;
    public static final int MENU_EXIT = 5;

    // ===== Regex validate =====
    // Chap nhan moi chuoi khong rong (ma, ten, dia hinh, tu khoa tim kiem)
    public static final String REGEX_ANY = ".+";

    // ===== Gioi han nghiep vu =====
    // De bai: nhap thong tin cua 11 quoc gia
    public static final int MAX_COUNTRIES = 11;
}
