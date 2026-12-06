package utils;

import java.util.Scanner;

/**
 * Nhap du lieu tu ban phim: in loi nhac, doc 1 dong, kiem tra, sai thi bao loi va nhap lai.
 */
public final class InputHelper {

    private static final Scanner SCANNER = new Scanner(System.in);

    // Ham kiem tra mot chuoi nhap: tra ve gia tri hop le hoac nem Exception
    @FunctionalInterface
    private interface IChecker<T> {

        // Kiem tra va doi chuoi nhap sang gia tri kieu T
        T check(String input) throws Exception;
    }

    // Ngan tao doi tuong vi lop chi chua ham static
    private InputHelper() {
    }

    // Lap in loi nhac va doc lai cho den khi hop le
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

    // Nhap chuoi khong rong
    public static String inputString(String prompt) {
        return inputUntilValid(prompt, Validation::checkNotEmpty);
    }

    // Nhap diem mot mon hoc
    public static double inputMark(String prompt, String subject) {
        return inputUntilValid(prompt, input -> Validation.checkMark(input, subject));
    }

    // Nhap lua chon Yes/No
    public static boolean inputYesNo(String prompt) {
        return inputUntilValid(prompt, Validation::checkYesNo);
    }
}
