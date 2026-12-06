package repository;

import java.util.ArrayList;
import java.util.List;
import model.EastAsiaCountries;

/**
 * Repository luu danh sach quoc gia trong bo nho (chi them va lay, khong co nghiep vu).
 */
public class CountryRepository {

    private final List<EastAsiaCountries> countryList;

    // Tao kho rong
    public CountryRepository() {
        this.countryList = new ArrayList<>();
    }

    // Luu mot quoc gia vao cuoi kho
    public void save(EastAsiaCountries country) {
        countryList.add(country);
    }

    // Lay toan bo quoc gia
    public List<EastAsiaCountries> findAll() {
        return new ArrayList<>(countryList);
    }
}
