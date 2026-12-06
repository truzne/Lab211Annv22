package constants;

/**
 * Chua cac hang so cau hinh: so lua chon menu, gioi han so luong.
 */
public final class Constants {

    /**
     * Ngan tao doi tuong vi lop chi chua hang so static.
     */
    private Constants() {
    }

    // Lua chon menu
    public static final int MENU_INPUT = 1;
    public static final int MENU_DISPLAY_RECENT = 2;
    public static final int MENU_SEARCH = 3;
    public static final int MENU_SORT = 4;
    public static final int MENU_EXIT = 5;

    // So quoc gia toi da (de bai: 11 quoc gia)
    public static final int MAX_COUNTRY = 11;
}
