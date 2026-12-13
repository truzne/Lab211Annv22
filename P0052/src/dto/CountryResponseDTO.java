package dto;

import java.util.ArrayList;
import java.util.List;

/**
 * DTO chieu VE: ket qua can hien thi (Service -> Controller -> View).
 */
public class CountryResponseDTO {

    private String message;
    private List<String> countryInfoList;

    // Tao DTO rong voi danh sach dong thong tin rong
    public CountryResponseDTO() {
        this.countryInfoList = new ArrayList<>();
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public List<String> getCountryInfoList() {
        return countryInfoList;
    }

    public void setCountryInfoList(List<String> countryInfoList) {
        this.countryInfoList = countryInfoList;
    }
}
