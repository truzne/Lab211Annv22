package utils;

import java.util.Scanner;

/**
 * Lop tien ich NHAP lieu tu ban phim.
 * Trach nhiem duy nhat (SRP): in loi nhac -> doc 1 dong -> goi Validation;
 * neu sai thi in loi va bat nhap lai dung truong do (khong quay ve dau).
 * Viec "kiem tra the nao" uy quyen cho Validation, lop nay chi lo "nhap lai".
 */
public final class InputHelper {

    // Mot Scanner duy nhat dung chung cho toan chuong trinh
    private static final Scanner SCANNER = new Scanner(System.in);

    /**
     * Ham kiem tra mot chuoi nhap: tra ve gia tri hop le hoac nem Exception.
     *
     * @param <T> kieu gia tri tra ve sau khi kiem tra
     */
    @FunctionalInterface
    private interface Checker<T> {

        /**
         * Kiem tra va chuyen chuoi nhap sang gia tri kieu T.
         *
         * @param input chuoi nguoi dung nhap
         * @return gia tri hop le
         * @throws Exception neu chuoi khong hop le
         */
        T check(String input) throws Exception;
    }

    /**
     * Constructor private: ngan tao doi tuong vi lop chi chua ham static.
     */
    private InputHelper() {
    }

    /**
     * Vong lap nhap chung: in loi nhac va doc lai cho den khi hop le.
     *
     * @param <T>     kieu gia tri tra ve
     * @param prompt  loi nhac in truoc khi nhap
     * @param checker ham kiem tra chuoi nhap
     * @return gia tri hop le dau tien nguoi dung nhap
     */
    private static <T> T inputUntilValid(String prompt, Checker<T> checker) {
        // Lap den khi checker khong nem loi
        while (true) {
            System.out.print(prompt);
            try {
                return checker.check(SCANNER.nextLine());
            } catch (Exception e) {
                // Sai -> in loi roi lap lai de nhap lai
                System.out.println(e.getMessage());
            }
        }
    }

    /**
     * Nhap chuoi khong rong.
     *
     * @param prompt loi nhac
     * @return chuoi hop le
     */
    public static String inputString(String prompt) {
        return inputUntilValid(prompt, Validation::checkNotEmpty);
    }

    /**
     * Nhap diem mot mon hoc.
     *
     * @param prompt  loi nhac
     * @param subject ten mon hoc, dung de ghep vao thong bao loi
     * @return diem hop le
     */
    public static double inputMark(String prompt, String subject) {
        return inputUntilValid(prompt, input -> Validation.checkMark(input, subject));
    }

    /**
     * Nhap lua chon Yes/No.
     *
     * @param prompt loi nhac
     * @return true neu chon Y, false neu chon N
     */
    public static boolean inputYesNo(String prompt) {
        return inputUntilValid(prompt, Validation::checkYesNo);
    }
}
