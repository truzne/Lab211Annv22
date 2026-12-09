package service;

import constants.Message;
import dto.AccountRequestDTO;
import dto.AccountResponseDTO;
import java.util.List;
import model.Account;
import repository.AccountRepository;

/**
 * Service chi chua nghiep vu tai khoan: nap du lieu, chong trung username, tim tai khoan.
 * Hai ham addAccount va find theo yeu cau cua de P0057.
 */
public class AccountService {

    private final AccountRepository accountRepository;

    // Tao Service cung Repository cua no
    public AccountService() {
        this.accountRepository = new AccountRepository();
    }

    // Nap cac tai khoan doc duoc tu file vao Collection
    public void loadAccounts(List<AccountRequestDTO> requestList) {
        // Doi tung DTO thanh Account roi dua vao kho
        for (AccountRequestDTO request : requestList) {
            accountRepository.add(convertToEntity(request));
        }
    }

    // Them tai khoan moi, nem loi neu trung username
    public void addAccount(AccountRequestDTO request) throws Exception {
        // Username khong duoc trung (khong phan biet hoa/thuong)
        for (Account account : accountRepository.findAll()) {
            // Da co nguoi dung ten nay -> bao loi
            if (account.getUsername().equalsIgnoreCase(request.getUsername())) {
                throw new Exception(Message.ERROR_DUPLICATE_USERNAME);
            }
        }

        accountRepository.save(convertToEntity(request));
    }

    // Tim tai khoan khop username va password trong Collection
    public AccountResponseDTO find(AccountRequestDTO request) throws Exception {
        // Duyet tung tai khoan trong kho
        for (Account account : accountRepository.findAll()) {
            // Username khong phan biet hoa/thuong, password phai khop chinh xac
            if (account.getUsername().equalsIgnoreCase(request.getUsername())
                    && account.getPassword().equals(request.getPassword())) {
                return convertToResponse(account);
            }
        }

        throw new Exception(Message.ERROR_LOGIN);
    }

    // Doi RequestDTO thanh Entity
    private Account convertToEntity(AccountRequestDTO request) {
        return new Account(request.getUsername(), request.getPassword());
    }

    // Doi Entity thanh ResponseDTO
    private AccountResponseDTO convertToResponse(Account account) {
        AccountResponseDTO response = new AccountResponseDTO();

        response.setUsername(account.getUsername());
        return response;
    }
}
