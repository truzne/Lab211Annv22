package view;

import constants.Message;
import model.EastAsiaCountries;

/**
 * View (tang hien thi) - mui ten "Response" tra ket qua ve cho User.
 * Trach nhiem duy nhat (SRP): nhan du lieu Controller gui sang, in tieu de
 * bang va nho tung quoc gia tu in dong cua minh (display()).
 * Khong goi Service/Repository, khong xu ly nghiep vu, khong doc ban phim.
 */
public class CountryView {

    // Cac quoc gia can hien thi (Controller gan vao)
    private EastAsiaCountries[] countries;
    // Thong bao can hien thi, thuong la loi (Controller gan vao)
    private String message;

    /**
     * Nhan danh sach quoc gia tu Controller.
     *
     * @param countries cac quoc gia can hien thi
     */
    public void setCountries(EastAsiaCountries[] countries) {
        this.countries = countries;
    }

    /**
     * Nhan thong bao tu Controller.
     *
     * @param message noi dung thong bao
     */
    public void setMessage(String message) {
        this.message = message;
    }

    /**
     * In tieu de bang roi in tung quoc gia mot dong.
     */
    public void displayCountries() {
        System.out.print(Message.TABLE_HEADER);
        // Moi quoc gia tu in dong cua minh bang display()
        for (EastAsiaCountries country : countries) {
            country.display();
        }
    }

    /**
     * In thong bao ra man hinh.
     */
    public void displayMessage() {
        System.out.println(message);
    }
}
