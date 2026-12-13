package main;

import constants.Constants;
import constants.Message;
import controller.CountryController;
import dto.CountryRequestDTO;
import java.util.Scanner;
import utils.Validation;

/**
 * Diem khoi dau: nhap du lieu bang Scanner va validate (qua Utils),
 * dong goi DTO roi chuyen cho Controller.
 */
public final class Main {

    private static final Scanner SCANNER = new Scanner(System.in);

    // Ham kiem tra mot chuoi nhap: tra ve gia tri hop le hoac nem Exception
    @FunctionalInterface
    private interface IChecker<T> {

        // Kiem tra va doi chuoi nhap sang gia tri kieu T
        T check(String input) throws Exception;
    }

    // Ngan tao doi tuong vi lop chi chua ham static
    private Main() {
    }

    // Chay vong lap menu den khi nguoi dung chon thoat
    public static void main(String[] args) {
        CountryController controller = new CountryController();
        int choice = 0;

        // Lap menu den khi chon Exit
        do {
            choice = inputInt(Message.MENU_PROMPT, Constants.MENU_INPUT, Constants.MENU_EXIT);

            // Moi lua chon la mot luong xu ly, chi goi View 1 lan
            switch (choice) {
                case Constants.MENU_INPUT:
                    controller.addCountry(inputCountry());
                    break;
                case Constants.MENU_DISPLAY_RECENT:
                    controller.displayRecentCountry();
                    break;
                case Constants.MENU_SEARCH:
                    controller.searchByName(inputString(Message.ENTER_SEARCH_NAME));
                    break;
                case Constants.MENU_SORT:
                    controller.displaySortedCountries();
                    break;
                default:
                    // Exit: khong lam gi, dieu kien while se dung vong lap
                    break;
            }
        } while (choice != Constants.MENU_EXIT);
    }

    // Nhap thong tin mot quoc gia va dong goi thanh RequestDTO
    private static CountryRequestDTO inputCountry() {
        CountryRequestDTO request = new CountryRequestDTO();

        request.setCountryCode(inputString(Message.ENTER_CODE));
        request.setCountryName(inputString(Message.ENTER_NAME));
        request.setTotalArea(inputPositiveFloat(Message.ENTER_AREA));
        request.setCountryTerrain(inputString(Message.ENTER_TERRAIN));

        return request;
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
    private static String inputString(String prompt) {
        return inputUntilValid(prompt, Validation::checkNotEmpty);
    }

    // Nhap so nguyen trong khoang [min, max]
    private static int inputInt(String prompt, int min, int max) {
        return inputUntilValid(prompt, input -> Validation.checkInt(input, min, max));
    }

    // Nhap so thuc (float) lon hon 0
    private static float inputPositiveFloat(String prompt) {
        return inputUntilValid(prompt, Validation::checkPositiveFloat);
    }
}
