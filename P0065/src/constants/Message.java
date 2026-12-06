package constants;

/**
 * Lop chua TAT CA chuoi hien thi cho nguoi dung (tieu de, loi nhac,
 * thong bao loi, dinh dang ket qua).
 * Trach nhiem duy nhat (SRP): quan ly noi dung chu, khong chua logic.
 */
public final class Message {

    /**
     * Constructor private: ngan tao doi tuong vi lop chi chua hang so static.
     */
    private Message() {
    }

    // ===== Tieu de chuong trinh =====
    public static final String TITLE = "====== Management Student Program ======";

    // ===== Ten mon hoc (dung cho loi nhac va thong bao loi) =====
    public static final String SUBJECT_MATHS = "Maths";
    public static final String SUBJECT_CHEMISTRY = "Chemistry";
    public static final String SUBJECT_PHYSICS = "Physics";

    // ===== Loi nhac nhap lieu (prompt) =====
    public static final String INPUT_NAME = "Name:";
    public static final String INPUT_CLASSES = "Classes:";
    public static final String INPUT_MARK = "%s:";
    public static final String INPUT_CONTINUE = "Do you want to enter more student information?(Y/N):";

    // ===== Thong bao loi nhap lieu (dung o tang utils) =====
    public static final String ERROR_EMPTY = "Input cannot be empty";
    public static final String ERROR_MARK_NOT_DIGIT = "%s is digit";
    public static final String ERROR_MARK_TOO_SMALL = "%s is greater than equal zero";
    public static final String ERROR_MARK_TOO_LARGE = "%s is less than equal ten";
    public static final String ERROR_YES_NO = "Please input Y or N";

    // ===== Dinh dang hien thi ket qua (dung o tang view) =====
    public static final String STUDENT_HEADER = "------ Student%d Info ------";
    public static final String STUDENT_NAME = "Name:%s";
    public static final String STUDENT_CLASSES = "Classes:%s";
    public static final String STUDENT_AVG = "AVG:%s";
    public static final String STUDENT_TYPE = "Type:%s";
    public static final String CLASSIFICATION_HEADER = "--------Classification Info -----";
    public static final String CLASSIFICATION_LINE = "%s: %s%%";
}
