package dto;

/**
 * DTO (Data Transfer Object) chua du lieu request dang nhap,
 * duoc Main thu thap tu nguoi dung roi truyen sang Controller -> Service.
 */
public class LoginRequestDTO {

    // So tai khoan nguoi dung nhap.
    private String username;
    // Mat khau nguoi dung nhap.
    private String password;
    // Ma captcha nguoi dung nhap (da duoc validate dinh dang truoc do).
    private String captchaInput;
    // Ma ngon ngu dang duoc chon (vi/en), dung de hien thi thong bao ket qua dung ngon ngu.
    private String languageCode;

    /**
     * Constructor khong tham so (chuan JavaBean).
     */
    public LoginRequestDTO() {
    }

    /**
     * Constructor co tham so - khoi tao day du thong tin request dang nhap.
     *
     * @param username     so tai khoan
     * @param password     mat khau
     * @param captchaInput ma captcha nguoi dung nhap
     * @param languageCode ma ngon ngu dang su dung
     */
    public LoginRequestDTO(String username, String password, String captchaInput,
            String languageCode) {
        this.username = username;
        this.password = password;
        this.captchaInput = captchaInput;
        this.languageCode = languageCode;
    }

    // ===== Getter/Setter chuan JavaBean cho tung thuoc tinh =====

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getCaptchaInput() {
        return captchaInput;
    }

    public void setCaptchaInput(String captchaInput) {
        this.captchaInput = captchaInput;
    }

    public String getLanguageCode() {
        return languageCode;
    }

    public void setLanguageCode(String languageCode) {
        this.languageCode = languageCode;
    }

}
