package constants;

/**
 * Lop chua TAT CA chuoi hien thi cho nguoi dung (menu, loi nhac, thong bao
 * loi, dinh dang bang).
 * Trach nhiem duy nhat (SRP): quan ly noi dung chu, khong chua logic.
 */
public final class Message {

    /**
     * Constructor private: ngan tao doi tuong vi lop chi chua hang so static.
     */
    private Message() {
    }

    // ===== Menu =====
    public static final String MENU = """
                                           MENU
            ==========================================================================
            1. Input the information of 11 countries in East Asia
            2. Display the information of country you've just input
            3. Search the information of country by user-entered name
            4. Display the information of countries sorted name in ascending order
            5. Exit
            ==========================================================================
            """;
    public static final String ENTER_CHOICE = "Enter your choice : ";

    // ===== Loi nhac nhap lieu (prompt) =====
    public static final String ENTER_CODE = "Enter code of country: ";
    public static final String ENTER_NAME = "Enter name of country: ";
    public static final String ENTER_AREA = "Enter total Area: ";
    public static final String ENTER_TERRAIN = "Enter terrain of country: ";
    public static final String ENTER_SEARCH_NAME = "Enter the name you want to search for: ";

    // ===== Thong bao loi nhap lieu (dung o tang utils) =====
    public static final String ERROR_EMPTY = "Input must not be empty!";
    public static final String ERROR_NOT_NUMBER = "Please input a number!";
    public static final String ERROR_INT_RANGE = "Please input an integer in range [%d, %d]!";
    public static final String ERROR_AREA_POSITIVE = "Total area must be greater than 0!";

    // ===== Thong bao loi nghiep vu (dung o tang service) =====
    public static final String ERROR_LIST_FULL = "The list is full, cannot add more than %d countries!";
    public static final String ERROR_EMPTY_LIST = "No country has been entered yet!";
    public static final String ERROR_NOT_FOUND = "No country found!";

    // ===== Dinh dang bang hien thi (dung o model.display() va view) =====
    public static final String ROW_FORMAT_COUNTRY = "%-16s%-16s%-16s%n";
    public static final String ROW_FORMAT_EAST_ASIA = "%-16s%-16s%-16s%-16s%n";
    public static final String TABLE_HEADER = String.format(ROW_FORMAT_EAST_ASIA,
            "ID", "Name", "Total Area", "Terrain");
}
