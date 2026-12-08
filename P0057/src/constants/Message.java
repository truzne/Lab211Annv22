package constants;

/**
 * Chua tat ca chuoi hien thi: menu, loi nhac, thong bao ket qua va thong bao loi.
 */
public final class Message {

    // Ngan tao doi tuong vi lop chi chua hang so static
    private Message() {
    }

    // Menu
    public static final String MENU = """
            ====== USER MANAGEMENT SYSTEM ======
            1. Create a new account
            2. Login system
            3. Exit
            """;
    public static final String ENTER_CHOICE = "> Choose: ";
    public static final String MENU_PROMPT = MENU + ENTER_CHOICE;

    // Loi nhac nhap lieu
    public static final String ENTER_USERNAME = "Enter Username: ";
    public static final String ENTER_PASSWORD = "Enter Password: ";

    // Thong bao ket qua
    public static final String SUCCESS_CREATE = "Create account successful!";
    public static final String SUCCESS_LOGIN = "Login successful!";

    // Thong bao loi nhap lieu
    public static final String ERROR_USERNAME
            = "You must enter least at 5 character, and no space!";
    public static final String ERROR_PASSWORD
            = "You must enter least at 6 character, and no space!";
    public static final String ERROR_NOT_NUMBER = "Please input a number!";
    public static final String ERROR_INT_RANGE = "Please input an integer in range [%d, %d]!";

    // Thong bao loi nghiep vu va loi file
    public static final String ERROR_DUPLICATE_USERNAME = "Username already exists!";
    public static final String ERROR_LOGIN = "Invalid user name or password";
    public static final String ERROR_READ_FILE = "Cannot read file user.dat!";
    public static final String ERROR_WRITE_FILE = "Cannot write to file user.dat!";
}
