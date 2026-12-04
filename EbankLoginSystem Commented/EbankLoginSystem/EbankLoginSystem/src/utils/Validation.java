package utils;

import constants.Constants;

/**
 * Lop tien ich (utility class) chua cac ham static de validate (kiem tra hop le)
 * du lieu nguoi dung nhap vao, dua tren cac regex dinh nghia trong Constants.
 */
public final class Validation {

    // Constructor private - ngan khong cho tao doi tuong Validation (chi dung ham static).
    private Validation() {
    }

    /**
     * Kiem tra chuoi username co dung dinh dang khong (10 chu so).
     *
     * @param input        chuoi nguoi dung vua nhap
     * @param errorMessage thong bao loi se nem ra neu khong hop le
     * @return chuoi username da duoc trim() neu hop le
     * @throws Exception neu input null hoac khong khop regex USERNAME
     */
    public static String getUsername(String input, String errorMessage) throws Exception {
        // Dieu kien khong hop le xay ra khi:
        // - input == null (khong co du lieu), HOAC
        // - input khong khop voi mau regex Constants.USERNAME (khong phai 10 chu so)
        if ((input == null) || (!input.matches(Constants.USERNAME))) {
            // Neu roi vao 1 trong 2 truong hop tren -> nem ngoai le kem thong bao loi.
            throw new Exception(errorMessage);
        }
        // Hop le -> tra ve chuoi da loai bo khoang trang thua o dau/cuoi.
        return input.trim();
    }

    /**
     * Kiem tra chuoi password co dung dinh dang khong (8-31 ky tu, co ca chu va so).
     *
     * @param input        chuoi nguoi dung vua nhap
     * @param errorMessage thong bao loi se nem ra neu khong hop le
     * @return chuoi password da duoc trim() neu hop le
     * @throws Exception neu input null hoac khong khop regex PASSWORD
     */
    public static String getPassword(String input, String errorMessage) throws Exception {
        // Tuong tu getUsername: khong hop le neu input null HOAC khong khop regex PASSWORD.
        if ((input == null) || (!input.matches(Constants.PASSWORD))) {
            throw new Exception(errorMessage);
        }
        return input.trim();
    }

    /**
     * Kiem tra chuoi captcha nguoi dung nhap co dung dinh dang khong
     * (dung 6 ky tu, chi gom chu va so). Ham nay CHI kiem tra dinh dang,
     * KHONG kiem tra co khop voi captcha da sinh ra hay khong (viec do
     * duoc thuc hien rieng ben Main).
     *
     * @param input        chuoi captcha nguoi dung vua nhap
     * @param errorMessage thong bao loi se nem ra neu sai dinh dang
     * @return chuoi captcha da duoc trim() neu dung dinh dang
     * @throws Exception neu input null hoac khong khop regex CAPTCHA
     */
    public static String getCaptcha(String input, String errorMessage) throws Exception {
        // Khong hop le neu input null HOAC khong khop regex CAPTCHA (khong dung 6 ky tu chu/so).
        if ((input == null) || (!input.matches(Constants.CAPTCHA))) {
            throw new Exception(errorMessage);
        }
        return input.trim();
    }

    /**
     * Kiem tra va chuyen doi lua chon menu (dang chuoi) sang so nguyen hop le (1, 2 hoac 3).
     *
     * @param input        chuoi lua chon nguoi dung vua nhap
     * @param errorMessage thong bao loi se nem ra neu khong hop le
     * @return gia tri int cua lua chon (1, 2 hoac 3) neu hop le
     * @throws Exception neu input khong phai la so, hoac ngoai khoang [1, 3]
     */
    public static int getMenuOption(String input, String errorMessage) throws Exception {
        try {
            // Buoc 1: co gang chuyen chuoi input thanh so nguyen.
            // Neu input khong phai dang so (vi du "abc") se nem NumberFormatException,
            // duoc bat o khoi catch ben duoi.
            int option = Integer.parseInt(input);

            // Buoc 2: dieu kien kiem tra gia tri co nam trong khoang cho phep khong.
            // Menu chi co 3 lua chon (1, 2, 3), nen option < 1 HOAC option > 3 la khong hop le.
            if ((option < 1) || (option > 3)) {
                throw new Exception(errorMessage);
            }
            // Hop le -> tra ve gia tri so nguyen tuong ung.
            return option;
        } catch (NumberFormatException e) {
            // Bat rieng loi chuyen doi kieu (input khong phai so hop le),
            // roi "chuyen doi" thanh Exception chung voi thong bao loi de dong nhat
            // voi cach xu ly loi cua cac ham validate khac trong lop nay.
            throw new Exception(errorMessage);
        }
    }

}
