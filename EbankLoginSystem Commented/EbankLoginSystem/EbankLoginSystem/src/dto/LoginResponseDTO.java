package dto;

/**
 * DTO chua ket qua xu ly dang nhap, duoc Service tra ve cho Controller
 * de Controller quyet dinh thong bao nao se hien thi cho nguoi dung.
 */
public class LoginResponseDTO {

    // true neu dang nhap thanh cong, false neu that bai.
    private boolean success;

    /**
     * Constructor khong tham so (chuan JavaBean).
     */
    public LoginResponseDTO() {
    }

    /**
     * Constructor co tham so - khoi tao ket qua dang nhap ngay khi tao doi tuong.
     *
     * @param success ket qua xac thuc: true = thanh cong, false = that bai
     */
    public LoginResponseDTO(boolean success) {
        this.success = success;
    }

    // ===== Getter/Setter chuan JavaBean =====
    // Luu y: dung "isSuccess" (khong phai "getSuccess") vi day la kieu boolean,
    // theo dung quy uoc JavaBean cho thuoc tinh boolean.

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

}
