package utils;

import constants.Constants;
import constants.Message;

/**
 * Lop tien ich kiem tra DINH DANG du lieu nhap (chuoi rong, diem, Y/N).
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
     * Kiem tra chuoi khong rong.
     *
     * @param input chuoi nguoi dung nhap
     * @return chuoi da trim neu hop le
     * @throws Exception neu chuoi null hoac chi gom khoang trang
     */
    public static String checkNotEmpty(String input) throws Exception {
        // Chuoi null hoac chi gom khoang trang -> loi rong
        if (input == null || input.trim().isEmpty()) {
            throw new Exception(Message.ERROR_EMPTY);
        }
        return input.trim();
    }

    /**
     * Kiem tra diem la so va nam trong khoang [MIN_MARK, MAX_MARK].
     *
     * @param input   chuoi nguoi dung nhap
     * @param subject ten mon hoc, dung de ghep vao thong bao loi
     * @return diem hop le
     * @throws Exception neu khong phai so hoac nam ngoai khoang cho phep
     */
    public static double checkMark(String input, String subject) throws Exception {
        String value = input.trim();
        // Rong hoac khong dung dinh dang so -> loi "is digit"
        if (!value.matches(Constants.REGEX_NUMBER)) {
            throw new Exception(String.format(Message.ERROR_MARK_NOT_DIGIT, subject));
        }
        double mark = Double.parseDouble(value);
        // Nho hon gia tri nho nhat -> loi qua nho
        if (mark < Constants.MIN_MARK) {
            throw new Exception(String.format(Message.ERROR_MARK_TOO_SMALL, subject));
        }
        // Lon hon gia tri lon nhat -> loi qua lon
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
        String value = input.trim();
        // Y hoac y -> dong y nhap tiep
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
