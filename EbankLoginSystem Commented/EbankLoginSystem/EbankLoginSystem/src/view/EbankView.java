package view;

/**
 * View (tang giao dien) chiu trach nhiem hien thi ket qua dang nhap ra man hinh (console).
 * Trong mo hinh MVC, View khong tu xu ly nghiep vu, chi nhan du lieu da xu ly xong
 * tu Controller roi hien thi.
 */
public class EbankView {

    // Thong bao ket qua dang nhap se duoc hien thi (do Controller gan vao truoc do).
    private String loginResultMessage;

    /**
     * In thong bao ket qua dang nhap hien tai ra man hinh console.
     */
    public void displayLoginResult() {
        System.out.println(loginResultMessage);
    }

    /**
     * Setter nhan thong tin ket qua (thanh cong/that bai) tu Controller
     * de chuan bi hien thi.
     *
     * @param loginResultMessage noi dung thong bao can hien thi
     */
    public void setLoginResultMessage(String loginResultMessage) {
        this.loginResultMessage = loginResultMessage;
    }

}
