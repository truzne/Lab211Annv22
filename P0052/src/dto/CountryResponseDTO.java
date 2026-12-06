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

    // Lay thong bao
    public String getMessage() {
        return message;
    }

    // Gan thong bao
    public void setMessage(String newMessage) {
        this.message = newMessage;
    }

    // Lay cac dong thong tin quoc gia
    public List<String> getCountryInfoList() {
        return countryInfoList;
    }

    // Gan cac dong thong tin quoc gia
    public void setCountryInfoList(List<String> newInfoList) {
        this.countryInfoList = newInfoList;
    }
}
