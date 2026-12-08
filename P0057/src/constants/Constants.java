package constants;

/**
 * Chua cac hang so cau hinh: lua chon menu, regex, ten file va ky tu phan cach.
 */
public final class Constants {

    // Ngan tao doi tuong vi lop chi chua hang so static
    private Constants() {
    }

    // Lua chon menu
    public static final int MENU_CREATE = 1;
    public static final int MENU_LOGIN = 2;
    public static final int MENU_EXIT = 3;

    // Username it nhat 5 ky tu, password it nhat 6 ky tu, deu khong co khoang trang
    public static final String REGEX_USERNAME = "\\S{5,}";
    public static final String REGEX_PASSWORD = "\\S{6,}";

    // File luu tai khoan: moi dong gom username va password cach nhau boi 1 khoang trang
    public static final String FILE_NAME = "user.dat";
    public static final String SEPARATOR = " ";
    public static final int FIELD_COUNT = 2;
}
