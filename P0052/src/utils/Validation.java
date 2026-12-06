package utils;

import constants.Message;

/**
 * Lop tien ich kiem tra DINH DANG du lieu nhap (chuoi rong, regex, so).
 * Trach nhiem duy nhat (SRP): nhan chuoi -> tra ve gia tri hop le hoac nem loi.
 * Ham "thuan": khong doc ban phim, khong in ra man hinh, khong biet nghiep vu.
 */
public final class Validation {

    /**
     * Constructor private: ngan tao doi tuong vi lop chi chua ham static.
     */
    private Validation() {
    }

    /**
     * Kiem tra chuoi khong rong va khop regex.
     *
     * @param input        chuoi nguoi dung nhap
     * @param regex        mau regex can khop
     * @param errorMessage thong bao loi neu khong khop regex
     * @return chuoi da trim neu hop le
     * @throws Exception neu chuoi rong hoac khong khop regex
     */
    public static String checkString(String input, String regex, String errorMessage)
            throws Exception {
        // Chuoi null hoac chi gom khoang trang -> loi rong
        if (input == null || input.trim().isEmpty()) {
            throw new Exception(Message.ERROR_EMPTY);
        }
        String value = input.trim();
        // Khong khop mau regex -> loi dinh dang
        if (!value.matches(regex)) {
            throw new Exception(errorMessage);
        }
        return value;
    }

    /**
     * Kiem tra chuoi la so nguyen nam trong khoang [min, max].
     *
     * @param input chuoi nguoi dung nhap
     * @param min   gia tri nho nhat cho phep
     * @param max   gia tri lon nhat cho phep
     * @return so nguyen hop le
     * @throws Exception neu khong phai so hoac nam ngoai khoang
     */
    public static int checkInt(String input, int min, int max) throws Exception {
        int value;
        try {
            value = Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            // Khong chuyen duoc sang so -> loi khong phai so
            throw new Exception(Message.ERROR_NOT_NUMBER);
        }
        // Nam ngoai khoang cho phep -> loi khoang
        if (value < min || value > max) {
            throw new Exception(String.format(Message.ERROR_INT_RANGE, min, max));
        }
        return value;
    }

    /**
     * Kiem tra chuoi la so thuc (float) lon hon 0.
     *
     * @param input chuoi nguoi dung nhap
     * @return so thuc duong hop le
     * @throws Exception neu khong phai so hoac khong lon hon 0
     */
    public static float checkPositiveFloat(String input) throws Exception {
        float value;
        try {
            value = Float.parseFloat(input.trim());
        } catch (NumberFormatException e) {
            // Khong chuyen duoc sang so -> loi khong phai so
            throw new Exception(Message.ERROR_NOT_NUMBER);
        }
        // Khong lon hon 0 (am, bang 0, NaN) hoac vo cuc -> loi dien tich
        if (!(value > 0) || Float.isInfinite(value)) {
            throw new Exception(Message.ERROR_AREA_POSITIVE);
        }
        return value;
    }
}
