package service;

import constants.Constants;
import constants.Message;
import java.util.Comparator;
import java.util.List;
import model.EastAsiaCountries;
import repository.CountryRepository;

/**
 * Service (tang nghiep vu) quan ly cac quoc gia Dong A - phan "Model" trong
 * so do MVC cung voi Repository va Entity. Ten lop va 4 ten ham theo dung de P0052.
 * Trach nhiem duy nhat (SRP): xu ly quy tac nghiep vu (dien tich > 0, toi da
 * 11 quoc gia, khong tim thay, danh sach rong) va sap xep.
 * Khong doc ban phim, khong in ra man hinh: loi duoc nem bang Exception
 * de Controller chuyen sang View.
 */
public class ManageEastAsiaCountries {

    // Repository dung de truy xuat du lieu quoc gia
    private final CountryRepository countryRepository;

    /**
     * Khoi tao Service cung Repository cua no.
     */
    public ManageEastAsiaCountries() {
        countryRepository = new CountryRepository();
    }

    /**
     * Them thong tin mot quoc gia sau khi kiem tra quy tac nghiep vu.
     *
     * @param country thong tin quoc gia nguoi dung nhap
     * @throws Exception neu dien tich khong lon hon 0 hoac danh sach da du 11 quoc gia
     */
    public void addCountryInformation(EastAsiaCountries country) throws Exception {
        // Quy tac nghiep vu: tong dien tich phai lon hon 0
        if (!(country.getTotalArea() > 0)) {
            throw new Exception(Message.ERROR_AREA_POSITIVE);
        }
        // Quy tac nghiep vu: de bai chi quan ly toi da 11 quoc gia
        if (countryRepository.count() >= Constants.MAX_COUNTRIES) {
            throw new Exception(String.format(Message.ERROR_LIST_FULL, Constants.MAX_COUNTRIES));
        }
        countryRepository.save(country);
    }

    /**
     * Lay quoc gia vua duoc nhap gan nhat.
     *
     * @return quoc gia nhap gan nhat
     * @throws Exception neu chua nhap quoc gia nao
     */
    public EastAsiaCountries getRecentlyEnteredInformation() throws Exception {
        EastAsiaCountries country = countryRepository.findLast();
        // Chua co du lieu -> bao loi de Controller chuyen sang View
        if (country == null) {
            throw new Exception(Message.ERROR_EMPTY_LIST);
        }
        return country;
    }

    /**
     * Tim quoc gia theo ten (chua tu khoa, khong phan biet hoa/thuong).
     *
     * @param name ten quoc gia nguoi dung nhap de tim
     * @return mang cac quoc gia khop
     * @throws Exception neu khong tim thay quoc gia nao
     */
    public EastAsiaCountries[] searchInformationByName(String name) throws Exception {
        List<EastAsiaCountries> foundList = countryRepository.findByNameContaining(name);
        // Khong co ket qua -> bao loi de Controller chuyen sang View
        if (foundList.isEmpty()) {
            throw new Exception(Message.ERROR_NOT_FOUND);
        }
        return foundList.toArray(new EastAsiaCountries[0]);
    }

    /**
     * Sap xep cac quoc gia theo ten tang dan (khong phan biet hoa/thuong).
     *
     * @return mang quoc gia da sap xep (kho goc giu nguyen thu tu nhap)
     * @throws Exception neu chua nhap quoc gia nao
     */
    public EastAsiaCountries[] sortInformationByAscendingOrder() throws Exception {
        // findAll() tra ve ban sao nen sap xep o day khong doi thu tu trong kho
        List<EastAsiaCountries> countryList = countryRepository.findAll();
        // Chua co du lieu -> bao loi de Controller chuyen sang View
        if (countryList.isEmpty()) {
            throw new Exception(Message.ERROR_EMPTY_LIST);
        }
        countryList.sort(Comparator.comparing(EastAsiaCountries::getCountryName,
                String.CASE_INSENSITIVE_ORDER));
        return countryList.toArray(new EastAsiaCountries[0]);
    }
}
