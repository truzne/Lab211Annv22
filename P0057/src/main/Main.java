package main;

import constants.Constants;
import constants.Message;
import controller.AccountController;
import dto.AccountRequestDTO;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import utils.FileUtils;
import utils.InputHelper;

/**
 * Diem khoi dau J1.S.P0057: doc file, nhap va validate du lieu (qua Utils),
 * dong goi DTO roi chuyen cho Controller.
 */
public final class Main {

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
            choice = InputHelper.inputInt(Message.MENU_PROMPT,
                    Constants.MENU_CREATE, Constants.MENU_EXIT);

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

        request.setUsername(InputHelper.inputString(Message.ENTER_USERNAME,
                Constants.REGEX_USERNAME, Message.ERROR_USERNAME));
        request.setPassword(InputHelper.inputString(Message.ENTER_PASSWORD,
                Constants.REGEX_PASSWORD, Message.ERROR_PASSWORD));

        return request;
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
