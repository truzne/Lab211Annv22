package utils;

import constants.Message;

/**
 * Kiem tra dinh dang du lieu nhap: hop le thi tra ve gia tri, sai thi nem Exception.
 */
public final class Validation {

    // Ngan tao doi tuong vi lop chi chua ham static
    private Validation() {
    }

    // Kiem tra chuoi khop regex (khong trim: khoang trang o dau/cuoi cung la khong hop le)
    public static String checkRegex(String input, String regex, String errorMessage)
            throws Exception {
        // Chuoi null hoac khong khop mau -> bao loi
        if ((input == null) || (!input.matches(regex))) {
            throw new Exception(errorMessage);
        }

        return input;
    }

    // Kiem tra chuoi la so nguyen trong khoang [min, max]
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
}
