package view;

import dto.AccountResponseDTO;

/**
 * View: nhan ResponseDTO tu Controller qua thuoc tinh va in ra man hinh.
 */
public class AccountView {

    private AccountResponseDTO responseDTO;

    public void setResponseDTO(AccountResponseDTO responseDTO) {
        this.responseDTO = responseDTO;
    }

    // In thong bao ket qua
    public void display() {
        System.out.println(responseDTO.getMessage());
    }
}
