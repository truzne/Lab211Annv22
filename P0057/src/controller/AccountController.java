package controller;

import constants.Message;
import dto.AccountRequestDTO;
import dto.AccountResponseDTO;
import java.io.IOException;
import java.util.List;
import service.AccountService;
import view.AccountView;

/**
 * Controller: nhan DTO tu Main, goi Service, gui ket qua sang View (goi View 1 lan moi luong).
 */
public class AccountController {

    private final AccountService accountService;
    private final AccountView accountView;

    // Tao Controller cung Service va View
    public AccountController() {
        this.accountService = new AccountService();
        this.accountView = new AccountView();
    }

    // Luong khoi dong: nap tai khoan doc tu file vao Collection
    public void loadAccounts(List<AccountRequestDTO> requestList) {
        accountService.loadAccounts(requestList);
    }

    // Luong 1: tao tai khoan moi
    public void createAccount(AccountRequestDTO request) {
        AccountResponseDTO response = new AccountResponseDTO();

        // Thu them tai khoan
        try {
            accountService.addAccount(request);
            response.setMessage(Message.SUCCESS_CREATE);
        } catch (IOException e) {
            // Khong ghi duoc user.dat -> bao loi file
            response.setMessage(Message.ERROR_WRITE_FILE);
        } catch (Exception e) {
            // Trung username -> dung loi lam ket qua
            response.setMessage(e.getMessage());
        }

        accountView.setResponseDTO(response);
        accountView.display();
    }

    // Luong 2: dang nhap
    public void login(AccountRequestDTO request) {
        AccountResponseDTO response = new AccountResponseDTO();

        // Thu tim tai khoan khop
        try {
            response = accountService.find(request);
            response.setMessage(Message.SUCCESS_LOGIN);
        } catch (Exception e) {
            // Sai username hoac password -> dung loi lam ket qua
            response.setMessage(e.getMessage());
        }

        accountView.setResponseDTO(response);
        accountView.display();
    }

    // Luong loi: hien thi loi xay ra o Main (vi du khong doc duoc file)
    public void displayError(String message) {
        AccountResponseDTO response = new AccountResponseDTO();

        response.setMessage(message);
        accountView.setResponseDTO(response);
        accountView.display();
    }
}
