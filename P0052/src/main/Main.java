package main;

import constants.Constants;
import constants.Message;
import controller.CountryController;
import model.EastAsiaCountries;
import utils.InputHelper;

/**
 * Diem khoi dau chuong trinh - mui ten "Request" tu User toi Controller.
 * Trach nhiem duy nhat (SRP): hien menu, thu thap du lieu nguoi dung
 * (qua InputHelper), tao doi tuong EastAsiaCountries (dung kieu tham so
 * ma de P0052 quy dinh cho addCountryInformation) roi chuyen cho Controller.
 * Khong xu ly nghiep vu, khong goi Service/Repository, khong in ket qua.
 */
public class Main {

    /**
     * Ham main: chay vong lap menu den khi nguoi dung chon thoat.
     *
     * @param args tham so dong lenh (khong dung)
     */
    public static void main(String[] args) {
        CountryController controller = new CountryController();
        int choice;
        // Vong lap menu: lap lai den khi nguoi dung chon Exit
        do {
            choice = InputHelper.inputInt(Message.MENU + Message.ENTER_CHOICE,
                    Constants.MENU_INPUT, Constants.MENU_EXIT);
            // Re nhanh theo lua chon, moi nhanh chi gom: nhap -> goi Controller
            switch (choice) {
                case Constants.MENU_INPUT:
                    controller.addCountry(inputCountry());
                    break;
                case Constants.MENU_DISPLAY_RECENT:
                    controller.displayRecentCountry();
                    break;
                case Constants.MENU_SEARCH:
                    controller.searchByName(inputSearchName());
                    break;
                case Constants.MENU_SORT:
                    controller.displaySortedCountries();
                    break;
                default:
                    // MENU_EXIT: khong lam gi, dieu kien while se ket thuc vong lap
                    break;
            }
        } while (choice != Constants.MENU_EXIT);
    }

    /**
     * Thu thap thong tin mot quoc gia (ma, ten, dien tich, dia hinh).
     *
     * @return doi tuong quoc gia chua du lieu da hop le dinh dang
     */
    private static EastAsiaCountries inputCountry() {
        String code = InputHelper.inputString(Message.ENTER_CODE,
                Constants.REGEX_ANY, Message.ERROR_EMPTY);
        String name = InputHelper.inputString(Message.ENTER_NAME,
                Constants.REGEX_ANY, Message.ERROR_EMPTY);
        float totalArea = InputHelper.inputPositiveFloat(Message.ENTER_AREA);
        String terrain = InputHelper.inputString(Message.ENTER_TERRAIN,
                Constants.REGEX_ANY, Message.ERROR_EMPTY);
        return new EastAsiaCountries(code, name, totalArea, terrain);
    }

    /**
     * Thu thap ten quoc gia can tim.
     *
     * @return ten khong rong
     */
    private static String inputSearchName() {
        return InputHelper.inputString(Message.ENTER_SEARCH_NAME,
                Constants.REGEX_ANY, Message.ERROR_EMPTY);
    }
}
