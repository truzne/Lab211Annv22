package model;

/**
 * Entity (thuc the) mo ta mot tai khoan ngan hang, gom username va password.
 * Duoc dung boi AccountRepository de luu tru va tim kiem du lieu tai khoan.
 */
public class Account {

    // So tai khoan (dung lam ten dang nhap).
    private String username;
    // Mat khau tuong ung voi tai khoan.
    private String password;

    /**
     * Constructor rong (khong tham so) - can thiet de co the khoi tao doi tuong
     * roi gan gia tri sau bang setter (theo chuan JavaBean).
     */
    public Account() {
    }

    /**
     * Constructor co tham so - khoi tao truc tiep username va password khi tao doi tuong.
     *
     * @param username so tai khoan
     * @param password mat khau
     */
    public Account(String username, String password) {
        this.username = username;
        this.password = password;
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

    /**
     * Dinh dang doi tuong Account thanh chuoi de debug/in log.
     * Chi in username, KHONG in password ra man hinh de tranh lo thong tin nhay cam.
     */
    @Override
    public String toString() {
        // Dung StringBuilder de noi chuoi hieu qua hon so voi toan tu "+"
        return new StringBuilder("Account{username='").append(username).append("'}").toString();
    }
}
