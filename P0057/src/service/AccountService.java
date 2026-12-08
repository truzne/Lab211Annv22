package service;

import constants.Message;
import dto.AccountRequestDTO;
import dto.AccountResponseDTO;
import java.io.IOException;
import java.util.List;
import model.Account;
import repository.AccountRepository;

/**
 * Service nghiep vu tai khoan: nap du lieu, chong trung username, dang nhap.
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

    // Them tai khoan moi, nem loi neu trung username hoac khong ghi duoc file
    public void addAccount(AccountRequestDTO request) throws Exception {
        // Username khong duoc trung (khong phan biet hoa/thuong)
        for (Account account : accountRepository.findAll()) {
            // Da co nguoi dung ten nay -> bao loi
            if (account.getUsername().equalsIgnoreCase(request.getUsername())) {
                throw new Exception(Message.ERROR_DUPLICATE_USERNAME);
            }
        }

        // Thu ghi tai khoan moi xuong file
        try {
            accountRepository.save(convertToEntity(request));
        } catch (IOException e) {
            // Loi he thong file -> doi thanh thong bao de hieu
            throw new Exception(Message.ERROR_WRITE_FILE);
        }
    }

    // Tim tai khoan khop username va password trong Collection de dang nhap
    public AccountResponseDTO find(AccountRequestDTO request) throws Exception {
        AccountResponseDTO response = new AccountResponseDTO();

        // Duyet tung tai khoan trong kho
        for (Account account : accountRepository.findAll()) {
            // Username khong phan biet hoa/thuong, password phai khop chinh xac
            if (account.getUsername().equalsIgnoreCase(request.getUsername())
                    && account.getPassword().equals(request.getPassword())) {
                response.setMessage(Message.SUCCESS_LOGIN);
                return response;
            }
        }

        throw new Exception(Message.ERROR_LOGIN);
    }

    // Doi RequestDTO thanh Entity
    private Account convertToEntity(AccountRequestDTO request) {
        return new Account(request.getUsername(), request.getPassword());
    }
}
