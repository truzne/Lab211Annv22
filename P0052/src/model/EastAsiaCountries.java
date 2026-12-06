package model;

import constants.Message;

/**
 * Entity quoc gia Dong A - ke thua Country, them thuoc tinh dia hinh.
 * Trach nhiem duy nhat (SRP): giu thong tin cua mot quoc gia Dong A
 * va tu in ra mot dong day du (ma, ten, dien tich, dia hinh).
 */
public class EastAsiaCountries extends Country {

    // Dia hinh cua quoc gia
    private String countryTerrain;

    /**
     * Constructor day du tham so: goi constructor lop cha cho 3 thuoc tinh chung.
     *
     * @param countryCode    ma quoc gia
     * @param countryName    ten quoc gia
     * @param totalArea      tong dien tich
     * @param countryTerrain dia hinh
     */
    public EastAsiaCountries(String countryCode, String countryName, float totalArea,
            String countryTerrain) {
        super(countryCode, countryName, totalArea);
        this.countryTerrain = countryTerrain;
    }

    /**
     * Lay dia hinh.
     *
     * @return dia hinh cua quoc gia
     */
    public String getCountryTerrain() {
        return countryTerrain;
    }

    /**
     * Gan dia hinh.
     *
     * @param countryTerrain dia hinh moi
     */
    public void setCountryTerrain(String countryTerrain) {
        this.countryTerrain = countryTerrain;
    }

    /**
     * Ghi de display() cua lop cha: in them cot dia hinh.
     */
    @Override
    public void display() {
        System.out.printf(Message.ROW_FORMAT_EAST_ASIA,
                countryCode, countryName, totalArea, countryTerrain);
    }
}
