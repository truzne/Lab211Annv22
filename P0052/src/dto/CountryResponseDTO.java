package dto;

import java.util.ArrayList;
import java.util.List;

/**
 * DTO chieu VE: ket qua can hien thi (Service -> Controller -> View).
 */
public class CountryResponseDTO {

    // Thong bao (thuong la loi), null neu khong co
    private String message;

    // Cac dong thong tin quoc gia can in
    private List<String> countryInfoList;

    /**
     * Tao DTO rong voi danh sach dong thong tin rong.
     */
    public CountryResponseDTO() {
        this.countryInfoList = new ArrayList<>();
    }

    /**
     * Lay thong bao.
     *
     * @return thong bao, hoac null neu khong co
     */
    public String getMessage() {
        return message;
    }

    /**
     * Gan thong bao.
     *
     * @param newMessage thong bao moi
     */
    public void setMessage(String newMessage) {
        this.message = newMessage;
    }

    /**
     * Lay cac dong thong tin quoc gia.
     *
     * @return danh sach dong thong tin
     */
    public List<String> getCountryInfoList() {
        return countryInfoList;
    }

    /**
     * Gan cac dong thong tin quoc gia.
     *
     * @param newInfoList danh sach dong thong tin moi
     */
    public void setCountryInfoList(List<String> newInfoList) {
        this.countryInfoList = newInfoList;
    }
}
