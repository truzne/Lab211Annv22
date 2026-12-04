package repository;

import java.util.ArrayList;
import java.util.List;
import model.Account;

/**
 * Repository (tang truy xuat du lieu) quan ly danh sach Account.
 * Trong bai nay du lieu la "mock data" (du lieu gia lap trong bo nho),
 * chua ket noi database that.
 */
public class AccountRepository {

    // Danh sach cac tai khoan hien co trong he thong (luu tam trong bo nho).
    private List<Account> accountList;

    /**
     * Constructor - khoi tao danh sach rong roi nap san du lieu mau vao.
     */
    public AccountRepository() {
        accountList = new ArrayList<>();
        loadMockData();
    }

    /**
     * Nap san 5 tai khoan mau vao danh sach de co du lieu test dang nhap.
     * Moi dong la mot lan goi constructor Account(username, password) roi add vao list.
     */
    private void loadMockData() {
        accountList.add(new Account("0123456789", "abc123456"));
        accountList.add(new Account("0123234344", "abc123456"));
        accountList.add(new Account("0133234345", "abc123456"));
        accountList.add(new Account("0123334567", "abc123456"));
        accountList.add(new Account("0123456785", "abc123456"));
    }

    /**
     * Tim kiem trong danh sach xem co tai khoan nao khop CA username va password khong.
     *
     * @param username so tai khoan can tim
     * @param password mat khau can tim
     * @return doi tuong Account neu tim thay tai khoan khop, hoac null neu khong tim thay
     */
    public Account findByUsernameAndPassword(String username, String password) {
        // Vong lap "for-each": duyet qua TUNG phan tu "account" trong accountList,
        // lap lai cho den khi het danh sach hoac tim thay ket qua (return som).
        for (Account account : accountList) {
            // Dieu kien kiem tra khop tai khoan:
            // - account.getUsername().equals(username): username phai giong het (phan biet hoa/thuong)
            // - account.getPassword().equals(password): password phai giong het
            // Ca hai dieu kien phai DONG THOI dung (toan tu &&) thi moi coi la tim thay.
            if ((account.getUsername().equals(username))
                    && (account.getPassword().equals(password))) {
                // Tim thay -> tra ve ngay tai khoan nay, dung vong lap tai day.
                return account;
            }
        }
        // Duyet het danh sach ma khong tim thay tai khoan nao khop -> tra ve null.
        return null;
    }
}
