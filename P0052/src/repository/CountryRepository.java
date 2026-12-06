package repository;

import java.util.ArrayList;
import java.util.List;
import model.EastAsiaCountries;

/**
 * Repository (tang truy xuat du lieu) luu danh sach quoc gia trong bo nho.
 * Trach nhiem duy nhat (SRP): luu / dem / tim / lay du lieu EastAsiaCountries.
 * Khong nem loi nghiep vu, khong in ra man hinh.
 */
public class CountryRepository {

    // Kho du lieu: danh sach quoc gia theo thu tu nhap
    private final List<EastAsiaCountries> countryList;

    /**
     * Khoi tao kho rong.
     */
    public CountryRepository() {
        countryList = new ArrayList<>();
    }

    /**
     * Luu mot quoc gia vao cuoi danh sach.
     *
     * @param country quoc gia can luu
     */
    public void save(EastAsiaCountries country) {
        countryList.add(country);
    }

    /**
     * Dem so quoc gia dang luu.
     *
     * @return so quoc gia trong kho
     */
    public int count() {
        return countryList.size();
    }

    /**
     * Lay quoc gia duoc nhap gan nhat.
     *
     * @return quoc gia cuoi danh sach, hoac null neu kho rong
     */
    public EastAsiaCountries findLast() {
        // Kho rong thi khong co quoc gia nao de tra ve
        if (countryList.isEmpty()) {
            return null;
        }
        return countryList.get(countryList.size() - 1);
    }

    /**
     * Tim cac quoc gia co ten chua tu khoa (khong phan biet hoa/thuong).
     *
     * @param keyword tu khoa can tim
     * @return danh sach quoc gia khop (rong neu khong co)
     */
    public List<EastAsiaCountries> findByNameContaining(String keyword) {
        List<EastAsiaCountries> result = new ArrayList<>();
        String lowerKeyword = keyword.toLowerCase();
        // Duyet tung quoc gia trong kho
        for (EastAsiaCountries country : countryList) {
            // Ten chua tu khoa thi dua vao ket qua
            if (country.getCountryName().toLowerCase().contains(lowerKeyword)) {
                result.add(country);
            }
        }
        return result;
    }

    /**
     * Lay toan bo quoc gia.
     *
     * @return ban sao danh sach (sap xep ban sao khong anh huong kho)
     */
    public List<EastAsiaCountries> findAll() {
        return new ArrayList<>(countryList);
    }
}
