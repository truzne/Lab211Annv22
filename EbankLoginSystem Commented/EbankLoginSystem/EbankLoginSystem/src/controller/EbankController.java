package controller;

import dto.LoginRequestDTO;
import dto.LoginResponseDTO;
import service.EbankService;
import utils.CaptchaUtils;
import view.EbankView;

/**
 * Controller (tang dieu phoi) trong mo hinh MVC.
 * Nhiem vu: nhan du lieu tu Main, goi Service de xu ly nghiep vu,
 * roi chuyen ket qua sang View de hien thi. Controller khong tu xu ly
 * logic nghiep vu va khong tu hien thi ra man hinh.
 *
 * Controller co 2 diem vao duoc Main goi toi:
 * - isCaptchaMatch(...): goi ngay trong vong lap nhap captcha, can phan hoi tuc thi.
 *   Uy quyen truc tiep cho utils.CaptchaUtils (khong qua Service) vi day chi la
 *   thao tac so sanh chuoi, khong phai nghiep vu can truy xuat du lieu tai khoan.
 * - processLogin(...): goi 1 lan duy nhat sau khi ca 3 truong (username, password,
 *   captcha) da duoc nhap va xac thuc hop le.
 */
public class EbankController {

    // Doi tuong Service dung de xu ly nghiep vu xac thuc dang nhap (username/password).
    private EbankService serviceEbank;
    // Doi tuong View dung de hien thi ket qua ra man hinh.
    private EbankView viewEbank;
    // Du lieu request dang nhap hien tai (duoc Main truyen vao qua setLoginRequestDTO).
    private LoginRequestDTO loginRequestDTO;

    /**
     * Constructor - khoi tao san Service va View de Controller su dung.
     */
    public EbankController() {
        serviceEbank = new EbankService();
        viewEbank = new EbankView();
    }

    /**
     * Nhan va luu du lieu request dang nhap (username, password, captcha, ngon ngu)
     * ma Main da thu thap va validate tu nguoi dung.
     *
     * @param loginRequestDTO du lieu dang nhap can xu ly
     */
    public void setLoginRequestDTO(LoginRequestDTO loginRequestDTO) {
        this.loginRequestDTO = loginRequestDTO;
    }

    /**
     * Chuyen tiep yeu cau kiem tra captcha xuong CaptchaUtils.
     * Main goi ham nay ngay trong vong lap nhap captcha (truoc khi tao requestDTO),
     * de co the bao loi va sinh captcha moi ngay lap tuc neu nguoi dung nhap sai.
     *
     * @param captchaGenerate captcha he thong da sinh ra
     * @param captchaInput    captcha nguoi dung vua nhap
     * @return true neu khop, false neu khong khop
     */
    public boolean isCaptchaMatch(String captchaGenerate, String captchaInput) {
        return CaptchaUtils.isMatch(captchaGenerate, captchaInput);
    }

    /**
     * Dieu phoi toan bo qua trinh xu ly dang nhap:
     * 1) Goi Service.authenticate(...) de xac thuc username/password
     *    (captcha da duoc xac thuc rieng truoc do qua isCaptchaMatch, nen khong
     *    can kiem tra lai o day).
     * 2) Dua vao ket qua tra ve de chon thong bao thanh cong hay that bai.
     * 3) Gui thong bao da chon sang View de hien thi ra man hinh.
     *
     * @param successMessage thong bao se hien thi neu dang nhap thanh cong (theo dung ngon ngu dang chon)
     * @param failMessage    thong bao se hien thi neu dang nhap that bai (theo dung ngon ngu dang chon)
     */
    public void processLogin(String successMessage, String failMessage) {

        // Goi Service de xac thuc du lieu dang nhap, nhan ve DTO chua ket qua (thanh cong/that bai).
        LoginResponseDTO responseDTO = serviceEbank.authenticate(loginRequestDTO);
        // Bien tam de luu thong bao se hien thi cho nguoi dung.
        String resultMessage;

        // Dieu kien re nhanh dua tren ket qua xac thuc:
        if (responseDTO.isSuccess()) {
            // Neu dang nhap thanh cong -> dung thong bao thanh cong.
            resultMessage = successMessage;
        } else {
            // Nguoc lai (that bai) -> dung thong bao that bai.
            resultMessage = failMessage;
        }

        // Truyen thong bao da chon sang View...
        viewEbank.setLoginResultMessage(resultMessage);
        // ...roi yeu cau View hien thi ra man hinh.
        viewEbank.displayLoginResult();
    }
}
