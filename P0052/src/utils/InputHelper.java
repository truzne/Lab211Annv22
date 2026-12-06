package utils;

import java.util.Scanner;

/**
 * Nhap du lieu tu ban phim: in loi nhac, doc 1 dong, kiem tra, sai thi bao loi va nhap lai.
 */
public final class InputHelper {

    // Scanner dung chung cho toan chuong trinh
    private static final Scanner SCANNER = new Scanner(System.in);

    /**
     * Ham kiem tra mot chuoi nhap: tra ve gia tri hop le hoac nem Exception.
     *
     * @param <T> kieu gia tri tra ve
     */
    @FunctionalInterface
    private interface IChecker<T> {

        /**
         * Kiem tra va doi chuoi nhap sang gia tri kieu T.
         *
         * @param input chuoi nguoi dung nhap
         * @return gia tri hop le
         * @throws Exception neu chuoi khong hop le
         */
        T check(String input) throws Exception;
    }

    /**
     * Ngan tao doi tuong vi lop chi chua ham static.
     */
    private InputHelper() {
    }

    /**
     * Lap in loi nhac va doc lai cho den khi hop le.
     *
     * @param <T>     kieu gia tri tra ve
     * @param prompt  loi nhac
     * @param checker ham kiem tra chuoi nhap
     * @return gia tri hop le dau tien
     */
    private static <T> T inputUntilValid(String prompt, IChecker<T> checker) {
        // Lap den khi checker khong nem loi
        while (true) {
            System.out.print(prompt);

            // Thu kiem tra chuoi vua nhap
            try {
                return checker.check(SCANNER.nextLine());
            } catch (Exception e) {
                // Sai -> in loi roi nhap lai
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
     * Nhap so nguyen trong khoang [min, max].
     *
     * @param prompt loi nhac
     * @param min    gia tri nho nhat
     * @param max    gia tri lon nhat
     * @return so nguyen hop le
     */
    public static int inputInt(String prompt, int min, int max) {
        return inputUntilValid(prompt, input -> Validation.checkInt(input, min, max));
    }

    /**
     * Nhap so thuc (float) lon hon 0.
     *
     * @param prompt loi nhac
     * @return so thuc duong hop le
     */
    public static float inputPositiveFloat(String prompt) {
        return inputUntilValid(prompt, Validation::checkPositiveFloat);
    }
}
