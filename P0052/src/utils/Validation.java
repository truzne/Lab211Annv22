package utils;

import constants.Message;

/**
 * Kiem tra dinh dang du lieu nhap: hop le thi tra ve gia tri, sai thi nem Exception.
 */
public final class Validation {

    /**
     * Ngan tao doi tuong vi lop chi chua ham static.
     */
    private Validation() {
    }

    /**
     * Kiem tra chuoi khong rong.
     *
     * @param input chuoi nguoi dung nhap
     * @return chuoi da trim
     * @throws Exception neu chuoi null hoac chi gom khoang trang
     */
    public static String checkNotEmpty(String input) throws Exception {
        String value = (input == null) ? "" : input.trim();

        // Chuoi rong -> bao loi
        if (value.isEmpty()) {
            throw new Exception(Message.ERROR_EMPTY);
        }

        return value;
    }

    /**
     * Kiem tra chuoi la so nguyen trong khoang [min, max].
     *
     * @param input chuoi nguoi dung nhap
     * @param min   gia tri nho nhat
     * @param max   gia tri lon nhat
     * @return so nguyen hop le
     * @throws Exception neu khong phai so hoac ngoai khoang
     */
    public static int checkInt(String input, int min, int max) throws Exception {
        int value = 0;

        // Thu doi chuoi sang so nguyen
        try {
            value = Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            // Khong phai so -> bao loi
            throw new Exception(Message.ERROR_NOT_NUMBER);
        }

        // Ngoai khoang cho phep -> bao loi
        if ((value < min) || (value > max)) {
            throw new Exception(String.format(Message.ERROR_INT_RANGE, min, max));
        }

        return value;
    }

    /**
     * Kiem tra chuoi la so thuc (float) lon hon 0.
     *
     * @param input chuoi nguoi dung nhap
     * @return so thuc duong
     * @throws Exception neu khong phai so hoac khong lon hon 0
     */
    public static float checkPositiveFloat(String input) throws Exception {
        float value = 0;

        // Thu doi chuoi sang so thuc
        try {
            value = Float.parseFloat(input.trim());
        } catch (NumberFormatException e) {
            // Khong phai so -> bao loi
            throw new Exception(Message.ERROR_NOT_NUMBER);
        }

        // Khong lon hon 0 (am, 0, NaN) hoac vo cuc -> bao loi
        if ((!(value > 0)) || Float.isInfinite(value)) {
            throw new Exception(Message.ERROR_AREA_POSITIVE);
        }

        return value;
    }
}
