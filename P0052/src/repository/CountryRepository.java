package repository;

import java.util.ArrayList;
import java.util.List;
import model.EastAsiaCountries;

/**
 * Repository luu danh sach quoc gia trong bo nho (chi them va lay, khong co nghiep vu).
 */
public class CountryRepository {

    // Kho du lieu: quoc gia theo thu tu nhap
    private final List<EastAsiaCountries> countryList;

    /**
     * Tao kho rong.
     */
    public CountryRepository() {
        this.countryList = new ArrayList<>();
    }

    /**
     * Luu mot quoc gia vao cuoi kho.
     *
     * @param country quoc gia can luu
     */
    public void save(EastAsiaCountries country) {
        countryList.add(country);
    }

    /**
     * Lay toan bo quoc gia.
     *
     * @return ban sao danh sach (sua ban sao khong anh huong kho)
     */
    public List<EastAsiaCountries> findAll() {
        return new ArrayList<>(countryList);
    }
}
