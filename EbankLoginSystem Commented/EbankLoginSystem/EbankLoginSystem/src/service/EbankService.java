package service;

import dto.LoginRequestDTO;
import dto.LoginResponseDTO;
import model.Account;
import repository.AccountRepository;

/**
 * Service (tang nghiep vu) xu ly logic xac thuc dang nhap.
 * Chiu trach nhiem "dich" du lieu request (DTO) thanh thao tac tra cuu du lieu,
 * roi "dong goi" ket qua thanh response (DTO) tra ve cho Controller.
 *
 * Luu y: viec so khop captcha KHONG con nam o day nua - da chuyen sang
 * utils.CaptchaUtils.isMatch(...) vi day chi la thao tac so sanh chuoi
 * thuan tuy, khong lien quan toi du lieu tai khoan/nghiep vu ngan hang.
 */
public class EbankService {

    // Repository dung de thao tac (tim kiem) du lieu tai khoan.
    private AccountRepository accountRepository;

    /**
     * Constructor - khoi tao repository de Service co the truy van du lieu.
     */
    public EbankService() {
        accountRepository = new AccountRepository();
    }

    /**
     * Xac thuc thong tin dang nhap (username + password) va tra ve ket qua.
     * Luu y: ham nay khong kiem tra captcha - captcha da duoc xac thuc rieng
     * (thanh cong) truoc do thong qua CaptchaUtils.isMatch(), ngay trong
     * vong lap nhap lieu o Main, truoc khi requestDTO nay duoc tao ra.
     *
     * @param requestDTO du lieu dang nhap nguoi dung da nhap (username, password, ...)
     * @return LoginResponseDTO chua ket qua thanh cong/that bai
     */
    public LoginResponseDTO authenticate(LoginRequestDTO requestDTO) {

        // Goi repository de tim tai khoan co username va password khop voi du lieu nhap vao.
        Account result = accountRepository.findByUsernameAndPassword(
                requestDTO.getUsername(), requestDTO.getPassword());

        // Dieu kien xac dinh ket qua dang nhap:
        // Neu "result" khac null (tuc la tim thay tai khoan khop) -> isSuccess = true.
        // Neu "result" la null (khong tim thay) -> isSuccess = false.
        boolean isSuccess = (result != null);

        // Dong goi ket qua vao DTO roi tra ve cho Controller.
        return new LoginResponseDTO(isSuccess);
    }

}
