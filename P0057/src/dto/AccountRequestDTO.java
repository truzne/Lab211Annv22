package dto;

/**
 * DTO chieu DI: tai khoan Main nhap tu ban phim hoac doc tu file (Main -> Controller -> Service).
 */
public class AccountRequestDTO {

    private String username;
    private String password;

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
}
