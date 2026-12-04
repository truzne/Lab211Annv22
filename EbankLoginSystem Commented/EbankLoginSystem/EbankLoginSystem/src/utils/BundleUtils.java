package utils;

import constants.Message;
import java.util.Locale;
import java.util.ResourceBundle;

/**
 * Lop tien ich quan ly ResourceBundle (kho chuoi da ngon ngu) theo ngon ngu
 * dang duoc nguoi dung chon (vi du: language/Message_vi.properties
 * hoac language/Message_en.properties).
 */
public final class BundleUtils {

    // Constructor private - ngan tao doi tuong BundleUtils (chi dung ham static).
    private BundleUtils() {
    }

    // Bien static luu ResourceBundle hien tai (dung chung cho toan bo chuong trinh,
    // vi chi co 1 ngon ngu duoc chon tai 1 thoi diem).
    private static ResourceBundle bundle;

    /**
     * Thiet lap ngon ngu cho bundle: nap lai file .properties tuong ung
     * voi ma ngon ngu duoc truyen vao (vi du "vi" -> Message_vi.properties).
     *
     * @param languageCode ma ngon ngu can dung ("vi" hoac "en")
     */
    public static void setLanguage(String languageCode) {
        // ResourceBundle.getBundle se tu dong tim file .properties co ten
        // "<BUNDLE_BASE_NAME>_<languageCode>.properties" va nap noi dung vao "bundle".
        bundle = ResourceBundle.getBundle(
                Message.BUNDLE_BASE_NAME,
                new Locale(languageCode)
        );
    }

    /**
     * Lay ResourceBundle hien tai (da duoc thiet lap boi setLanguage) de tra cuu chuoi.
     *
     * @return bundle hien tai dang su dung
     */
    public static ResourceBundle getBundle() {
        return bundle;
    }
}
