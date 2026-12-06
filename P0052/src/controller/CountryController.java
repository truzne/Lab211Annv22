package controller;

import dto.CountryRequestDTO;
import dto.CountryResponseDTO;
import service.ManageEastAsiaCountries;
import view.CountryView;

/**
 * Controller: nhan DTO tu Main, goi Service, gui ket qua sang View (goi View 1 lan moi luong).
 */
public class CountryController {

    // Service xu ly nghiep vu
    private final ManageEastAsiaCountries manageService;

    // View hien thi ket qua
    private final CountryView countryView;

    /**
     * Tao Controller cung Service va View.
     */
    public CountryController() {
        this.manageService = new ManageEastAsiaCountries();
        this.countryView = new CountryView();
    }

    /**
     * Luong 1: them quoc gia. Thanh cong thi khong in gi, loi thi hien thong bao.
     *
     * @param request thong tin quoc gia nguoi dung nhap
     */
    public void addCountry(CountryRequestDTO request) {
        CountryResponseDTO response = new CountryResponseDTO();

        // Thu them quoc gia
        try {
            manageService.addCountryInformation(request);
        } catch (Exception e) {
            // Vi pham nghiep vu -> gui loi sang View
            response.setMessage(e.getMessage());
            countryView.setResponseDTO(response);
            countryView.display();
        }
    }

    /**
     * Luong 2: hien thi quoc gia vua nhap gan nhat.
     */
    public void displayRecentCountry() {
        CountryResponseDTO response = new CountryResponseDTO();

        // Thu lay quoc gia gan nhat
        try {
            response = manageService.getRecentlyEnteredInformation();
        } catch (Exception e) {
            // Chua co du lieu -> dung loi lam ket qua
            response.setMessage(e.getMessage());
        }

        countryView.setResponseDTO(response);
        countryView.display();
    }

    /**
     * Luong 3: tim quoc gia theo ten.
     *
     * @param name tu khoa ten nguoi dung nhap
     */
    public void searchByName(String name) {
        CountryResponseDTO response = new CountryResponseDTO();

        // Thu tim quoc gia
        try {
            response = manageService.searchInformationByName(name);
        } catch (Exception e) {
            // Khong tim thay -> dung loi lam ket qua
            response.setMessage(e.getMessage());
        }

        countryView.setResponseDTO(response);
        countryView.display();
    }

    /**
     * Luong 4: hien thi quoc gia sap xep theo ten tang dan.
     */
    public void displaySortedCountries() {
        CountryResponseDTO response = new CountryResponseDTO();

        // Thu lay danh sach da sap xep
        try {
            response = manageService.sortInformationByAscendingOrder();
        } catch (Exception e) {
            // Chua co du lieu -> dung loi lam ket qua
            response.setMessage(e.getMessage());
        }

        countryView.setResponseDTO(response);
        countryView.display();
    }
}
