package main;

import constants.Constants;
import constants.Message;
import controller.CountryController;
import dto.CountryRequestDTO;
import utils.InputHelper;

/**
 * Diem khoi dau: nhap du lieu (qua Utils), dong goi DTO roi chuyen cho Controller.
 */
public final class Main {

    /**
     * Ngan tao doi tuong vi lop chi chua ham static.
     */
    private Main() {
    }

    /**
     * Chay vong lap menu den khi nguoi dung chon thoat.
     *
     * @param args tham so dong lenh (khong dung)
     */
    public static void main(String[] args) {
        CountryController controller = new CountryController();
        int choice = 0;

        // Lap menu den khi chon Exit
        do {
            choice = InputHelper.inputInt(Message.MENU_PROMPT,
                    Constants.MENU_INPUT, Constants.MENU_EXIT);

            // Moi lua chon la mot luong xu ly, chi goi View 1 lan
            switch (choice) {
                case Constants.MENU_INPUT:
                    controller.addCountry(inputCountry());
                    break;
                case Constants.MENU_DISPLAY_RECENT:
                    controller.displayRecentCountry();
                    break;
                case Constants.MENU_SEARCH:
                    controller.searchByName(InputHelper.inputString(Message.ENTER_SEARCH_NAME));
                    break;
                case Constants.MENU_SORT:
                    controller.displaySortedCountries();
                    break;
                default:
                    // Exit: khong lam gi, dieu kien while se dung vong lap
                    break;
            }
        } while (choice != Constants.MENU_EXIT);
    }

    /**
     * Nhap thong tin mot quoc gia va dong goi thanh RequestDTO.
     *
     * @return RequestDTO chua du lieu da hop le
     */
    private static CountryRequestDTO inputCountry() {
        CountryRequestDTO request = new CountryRequestDTO();

        request.setCountryCode(InputHelper.inputString(Message.ENTER_CODE));
        request.setCountryName(InputHelper.inputString(Message.ENTER_NAME));
        request.setTotalArea(InputHelper.inputPositiveFloat(Message.ENTER_AREA));
        request.setCountryTerrain(InputHelper.inputString(Message.ENTER_TERRAIN));

        return request;
    }
}
