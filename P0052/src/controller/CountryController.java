package controller;

import model.EastAsiaCountries;
import service.ManageEastAsiaCountries;
import view.CountryView;

/**
 * Controller (tang dieu phoi) trong mo hinh MVC.
 * Trach nhiem duy nhat (SRP): nhan Request tu Main -> goi Service (Model)
 * lay ket qua -> gui du lieu hoac loi sang View de hien thi.
 * Khong chua quy tac nghiep vu, khong doc ban phim, khong tu in ra man hinh.
 */
public class CountryController {

    // Tang Model: xu ly nghiep vu
    private final ManageEastAsiaCountries manageService;
    // Tang View: hien thi ket qua
    private final CountryView countryView;

    /**
     * Khoi tao Controller cung Service va View no dieu phoi.
     */
    public CountryController() {
        manageService = new ManageEastAsiaCountries();
        countryView = new CountryView();
    }

    /**
     * Dieu phoi chuc nang 1: them thong tin mot quoc gia.
     * Them thanh cong thi khong in gi, chi in thong bao khi bi tu choi.
     *
     * @param country thong tin quoc gia nguoi dung da nhap
     */
    public void addCountry(EastAsiaCountries country) {
        try {
            manageService.addCountryInformation(country);
        } catch (Exception e) {
            // Vi pham nghiep vu -> gui thong bao loi sang View
            countryView.setMessage(e.getMessage());
            countryView.displayMessage();
        }
    }

    /**
     * Dieu phoi chuc nang 2: hien thi quoc gia vua nhap gan nhat.
     */
    public void displayRecentCountry() {
        try {
            // Gom 1 quoc gia vao mang de View hien thi dung cung ham
            countryView.setCountries(
                    new EastAsiaCountries[]{manageService.getRecentlyEnteredInformation()});
            countryView.displayCountries();
        } catch (Exception e) {
            // Chua co du lieu -> gui thong bao loi sang View
            countryView.setMessage(e.getMessage());
            countryView.displayMessage();
        }
    }

    /**
     * Dieu phoi chuc nang 3: tim quoc gia theo ten.
     *
     * @param name ten quoc gia nguoi dung nhap de tim
     */
    public void searchByName(String name) {
        try {
            countryView.setCountries(manageService.searchInformationByName(name));
            countryView.displayCountries();
        } catch (Exception e) {
            // Khong tim thay -> gui thong bao loi sang View
            countryView.setMessage(e.getMessage());
            countryView.displayMessage();
        }
    }

    /**
     * Dieu phoi chuc nang 4: hien thi quoc gia sap xep theo ten tang dan.
     */
    public void displaySortedCountries() {
        try {
            countryView.setCountries(manageService.sortInformationByAscendingOrder());
            countryView.displayCountries();
        } catch (Exception e) {
            // Chua co du lieu -> gui thong bao loi sang View
            countryView.setMessage(e.getMessage());
            countryView.displayMessage();
        }
    }
}
