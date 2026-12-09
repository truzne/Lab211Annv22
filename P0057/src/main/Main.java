package main;

import constants.Constants;
import constants.Message;
import controller.AccountController;
import dto.AccountRequestDTO;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import utils.FileUtils;
import utils.Validation;

/**
 * Diem khoi dau J1.S.P0057: doc file, nhap du lieu bang Scanner va validate (qua Utils),
 * dong goi DTO roi chuyen cho Controller.
 */
public final class Main {

    private static final Scanner SCANNER = new Scanner(System.in);

    // Ngan tao doi tuong vi lop chi chua ham static
    private Main() {
    }

    // Nap tai khoan tu file roi chay vong lap menu den khi nguoi dung chon thoat
    public static void main(String[] args) {
        AccountController controller = new AccountController();
        int choice = 0;

        // Nap user.dat vao Collection truoc khi cho thao tac
        try {
            controller.loadAccounts(readAccounts());
        } catch (IOException e) {
            // Khong doc duoc file thi dung, tranh ghi trung tai khoan
            controller.displayError(Message.ERROR_READ_FILE);
            return;
        }

        // Lap menu den khi chon Exit
        do {
            choice = inputInt(Message.MENU_PROMPT, Constants.MENU_CREATE, Constants.MENU_EXIT);

            // Moi lua chon la mot luong xu ly, chi goi View 1 lan
            switch (choice) {
                case Constants.MENU_CREATE:
                    controller.createAccount(inputAccount());
                    break;
                case Constants.MENU_LOGIN:
                    controller.login(inputAccount());
                    break;
                default:
                    // Exit: khong lam gi, dieu kien while se dung vong lap
                    break;
            }
        } while (choice != Constants.MENU_EXIT);
    }

    // Nhap username, password va dong goi thanh RequestDTO
    private static AccountRequestDTO inputAccount() {
        AccountRequestDTO request = new AccountRequestDTO();

        request.setUsername(inputString(Message.ENTER_USERNAME,
                Constants.REGEX_USERNAME, Message.ERROR_USERNAME));
        request.setPassword(inputString(Message.ENTER_PASSWORD,
                Constants.REGEX_PASSWORD, Message.ERROR_PASSWORD));

        return request;
    }

    // Nhap chuoi khop regex, sai thi bao loi va nhap lai
    private static String inputString(String prompt, String regex, String errorMessage) {
        // Lap den khi nhap dung
        while (true) {
            System.out.print(prompt);

            // Kiem tra chuoi vua nhap
            try {
                return Validation.checkRegex(SCANNER.nextLine(), regex, errorMessage);
            } catch (Exception e) {
                // Sai dinh dang -> in loi roi nhap lai
                System.out.println(e.getMessage());
            }
        }
    }

    // Nhap so nguyen trong khoang [min, max], sai thi bao loi va nhap lai
    private static int inputInt(String prompt, int min, int max) {
        // Lap den khi nhap dung
        while (true) {
            System.out.print(prompt);

            // Kiem tra chuoi vua nhap
            try {
                return Validation.checkInt(SCANNER.nextLine(), min, max);
            } catch (Exception e) {
                // Khong phai so hoac ngoai khoang -> in loi roi nhap lai
                System.out.println(e.getMessage());
            }
        }
    }

    // Doc user.dat, doi moi dong thanh mot RequestDTO (bo qua dong sai dinh dang)
    private static List<AccountRequestDTO> readAccounts() throws IOException {
        List<AccountRequestDTO> requestList = new ArrayList<>();

        // Duyet tung dong trong file
        for (String line : FileUtils.readLines(Constants.FILE_NAME)) {
            String[] partArray = line.split(Constants.SEPARATOR);

            // Dong hop le phai co dung 2 phan: username va password
            if (partArray.length == Constants.FIELD_COUNT) {
                AccountRequestDTO request = new AccountRequestDTO();

                request.setUsername(partArray[0]);
                request.setPassword(partArray[1]);
                requestList.add(request);
            }
        }

        return requestList;
    }
}
