package repository;

import constants.Constants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import model.Account;
import utils.FileUtils;

/**
 * Repository giu danh sach tai khoan (Collection) va ghi tai khoan moi xuong user.dat.
 */
public class AccountRepository {

    private final List<Account> accountList;

    // Tao kho rong
    public AccountRepository() {
        this.accountList = new ArrayList<>();
    }

    // Dua mot tai khoan da co trong file vao Collection (khong ghi lai file)
    public void add(Account account) {
        accountList.add(account);
    }

    // Luu tai khoan moi: ghi noi vao cuoi file truoc, thanh cong moi dua vao Collection
    public void save(Account account) throws IOException {
        String line = String.join(Constants.SEPARATOR,
                account.getUsername(), account.getPassword());

        FileUtils.appendLine(Constants.FILE_NAME, line);
        accountList.add(account);
    }

    // Lay toan bo tai khoan
    public List<Account> findAll() {
        return new ArrayList<>(accountList);
    }
}
