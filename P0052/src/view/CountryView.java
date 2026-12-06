package view;

import constants.Message;
import dto.CountryResponseDTO;

/**
 * View: nhan ResponseDTO tu Controller qua thuoc tinh va in ra man hinh.
 */
public class CountryView {

    // Du lieu can hien thi (Controller gan vao)
    private CountryResponseDTO responseDTO;

    /**
     * Nhan ResponseDTO tu Controller.
     *
     * @param newResponseDTO ket qua can hien thi
     */
    public void setResponseDTO(CountryResponseDTO newResponseDTO) {
        this.responseDTO = newResponseDTO;
    }

    /**
     * In thong bao (neu co) va bang quoc gia (neu co) ra man hinh.
     */
    public void display() {
        // Co thong bao (loi) -> in ra
        if (responseDTO.getMessage() != null) {
            System.out.println(responseDTO.getMessage());
        }

        // Co quoc gia -> in tieu de bang roi tung dong
        if (!responseDTO.getCountryInfoList().isEmpty()) {
            System.out.println(Message.TABLE_HEADER);

            // In tung dong thong tin quoc gia
            for (String countryInfo : responseDTO.getCountryInfoList()) {
                System.out.println(countryInfo);
            }
        }
    }
}
