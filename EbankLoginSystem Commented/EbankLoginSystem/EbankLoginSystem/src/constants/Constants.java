package constants;

/**
 * Lop chua cac hang so (pattern regex) dung de validate du lieu dau vao.
 * Day la lop tien ich (utility class) nen khong duoc phep tao doi tuong.
 */
public final class Constants {

    // Constructor private de ngan khong cho lop khac khoi tao doi tuong Constants
    // (vi lop nay chi dung de chua hang so static, khong can instance).
    private Constants() {
    }

    // Regex kiem tra so tai khoan (username):
    // "\\d{10}" nghia la chuoi phai gom DUNG 10 ky tu, va moi ky tu deu la chu so (0-9).
    public static final String USERNAME = "\\d{10}";

    // Regex kiem tra mat khau (password):
    // - "(?=.*\\d.*)"      : dieu kien "lookahead" bat buoc chuoi phai chua it nhat 1 chu so.
    // - "(?=.*[a-zA-Z].*)" : dieu kien "lookahead" bat buoc chuoi phai chua it nhat 1 chu cai.
    // - ".{8,31}"          : do dai chuoi phai tu 8 den 31 ky tu.
    public static final String PASSWORD = "(?=.*\\d.*)(?=.*[a-zA-Z].*).{8,31}";

    // Regex kiem tra captcha:
    // "[a-zA-Z0-9]{6}" nghia la chuoi phai gom DUNG 6 ky tu, chi cho phep chu hoa, chu thuong hoac so.
    public static final String CAPTCHA = "[a-zA-Z0-9]{6}";
}
