package utils;

import constants.Constants;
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
     * Kiem tra diem la so va nam trong khoang [MIN_MARK, MAX_MARK].
     *
     * @param input   chuoi nguoi dung nhap
     * @param subject ten mon hoc, dung de ghep vao thong bao loi
     * @return diem hop le
     * @throws Exception neu khong phai so hoac ngoai khoang cho phep
     */
    public static double checkMark(String input, String subject) throws Exception {
        String value = (input == null) ? "" : input.trim();
        double mark = 0;

        // Rong hoac khong dung dinh dang so -> loi "is digit"
        if (!value.matches(Constants.REGEX_NUMBER)) {
            throw new Exception(String.format(Message.ERROR_MARK_NOT_DIGIT, subject));
        }

        mark = Double.parseDouble(value);

        // Nho hon diem toi thieu -> bao loi
        if (mark < Constants.MIN_MARK) {
            throw new Exception(String.format(Message.ERROR_MARK_TOO_SMALL, subject));
        }

        // Lon hon diem toi da -> bao loi
        if (mark > Constants.MAX_MARK) {
            throw new Exception(String.format(Message.ERROR_MARK_TOO_LARGE, subject));
        }

        return mark;
    }

    /**
     * Kiem tra lua chon Yes/No (khong phan biet hoa/thuong).
     *
     * @param input chuoi nguoi dung nhap
     * @return true neu la Y, false neu la N
     * @throws Exception neu khong phai Y hoac N
     */
    public static boolean checkYesNo(String input) throws Exception {
        String value = (input == null) ? "" : input.trim();

        // Y hoac y -> nhap tiep
        if (value.equalsIgnoreCase(Constants.YES)) {
            return true;
        }

        // N hoac n -> dung nhap
        if (value.equalsIgnoreCase(Constants.NO)) {
            return false;
        }

        throw new Exception(Message.ERROR_YES_NO);
    }
}
