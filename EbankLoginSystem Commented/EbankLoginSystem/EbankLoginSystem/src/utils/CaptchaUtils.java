package utils;

import java.util.Random;

/**
 * Lop tien ich xu ly moi thao tac lien quan toi captcha:
 * sinh chuoi captcha ngau nhien va so khop captcha nguoi dung nhap
 * voi captcha he thong da sinh ra.
 * Day la thao tac thuan tuy tren chuoi (khong dung toi du lieu tai khoan/DB),
 * nen duoc dat o tang Utils thay vi tang Service.
 */
public final class CaptchaUtils {

    // Constructor private - ngan khong cho tao doi tuong CaptchaUtils (chi dung ham static).
    private CaptchaUtils() {
    }

    /**
     * Sinh mot chuoi captcha ngau nhien gom 6 ky tu, moi ky tu co the la:
     * chu hoa (A-Z), chu thuong (a-z) hoac chu so (0-9).
     *
     * Nguyen ly: bang ma ASCII, cac ky tu A-Z co ma 65-90 (26 ky tu),
     * a-z co ma 97-122 (26 ky tu), 0-9 co ma 48-57 (10 ky tu).
     * Tong cong co 26 + 26 + 10 = 62 ky tu co the chon.
     *
     * @return chuoi captcha gom dung 6 ky tu ngau nhien
     */
    public static String generateCaptcha() {
        // Doi tuong sinh so ngau nhien.
        Random random = new Random();
        // Dung StringBuilder de noi tung ky tu lai thanh chuoi captcha cuoi cung.
        StringBuilder captchaBuilder = new StringBuilder();
        // "base": so ngau nhien trong khoang [0, 61], dai dien cho 1 trong 62 ky tu co the.
        int base;
        // "charCode": ma ASCII cuoi cung se duoc chuyen thanh ky tu (char).
        int charCode;

        // Vong lap "for": chay dung 6 lan (i tu 0 den 5) de sinh dung 6 ky tu cho captcha.
        for (int i = 0; i < 6; i++) {
            // Sinh so ngau nhien roi lay phan du chia cho 62 (Math.abs de dam bao khong am)
            // -> ket qua "base" luon nam trong khoang [0, 61].
            base = Math.abs(random.nextInt()) % 62;
            charCode = 0;

            // Dieu kien re nhanh de xac dinh "base" thuoc nhom ky tu nao trong 3 nhom (A-Z, a-z, 0-9):
            if (base < 26) {
                // Truong hop 1: base tu 0-25 -> anh xa sang chu hoa A-Z (ma ASCII 65-90).
                charCode = 65 + base;
            } else if (base < 52) {
                // Truong hop 2: base tu 26-51 -> anh xa sang chu thuong a-z (ma ASCII 97-122).
                // Tru di 26 de dua ve khoang bat dau tu 0 truoc khi cong voi ma goc 'a' (97).
                charCode = 97 + (base - 26);
            } else {
                // Truong hop 3 (con lai): base tu 52-61 -> anh xa sang chu so 0-9 (ma ASCII 48-57).
                // Tru di 52 de dua ve khoang bat dau tu 0 truoc khi cong voi ma goc '0' (48).
                charCode = 48 + (base - 52);
            }
            // Chuyen ma ASCII (charCode) thanh ky tu (char) roi noi vao chuoi ket qua.
            captchaBuilder.append((char) charCode);
        }
        // Sau khi vong lap ket thuc (du 6 ky tu), tra ve chuoi captcha hoan chinh.
        return captchaBuilder.toString();
    }

    /**
     * Kiem tra captcha nguoi dung nhap co khop voi captcha he thong da sinh ra khong.
     * Day la thao tac so sanh chuoi thuan tuy (khong dong cham du lieu tai khoan),
     * nen dat o Utils thay vi Service.
     *
     * @param captchaGenerate captcha he thong da sinh ra va hien thi cho nguoi dung
     * @param captchaInput    captcha nguoi dung vua nhap vao (da qua validate dinh dang)
     * @return true neu hai chuoi khop nhau (sau khi trim khoang trang thua), false neu khong khop
     */
    public static boolean isMatch(String captchaGenerate, String captchaInput) {
        // So sanh 2 chuoi sau khi loai bo khoang trang thua o dau/cuoi captchaGenerate.
        // captchaInput da duoc Validation.getCaptcha() trim() san tu truoc do.
        return captchaGenerate.trim().equals(captchaInput);
    }
}
