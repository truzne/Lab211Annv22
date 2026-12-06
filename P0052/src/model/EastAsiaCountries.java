package model;

import constants.Message;

/**
 * Entity quoc gia Dong A: ke thua Country, them dia hinh.
 */
public class EastAsiaCountries extends Country {

    // Dia hinh cua quoc gia
    private String countryTerrain;

    /**
     * Tao quoc gia Dong A, goi constructor lop cha cho 3 thuoc tinh chung.
     *
     * @param initialCode    ma quoc gia
     * @param initialName    ten quoc gia
     * @param initialArea    tong dien tich
     * @param initialTerrain dia hinh
     */
    public EastAsiaCountries(String initialCode, String initialName, float initialArea,
            String initialTerrain) {
        super(initialCode, initialName, initialArea);
        this.countryTerrain = initialTerrain;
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
     * @param newTerrain dia hinh moi
     */
    public void setCountryTerrain(String newTerrain) {
        this.countryTerrain = newTerrain;
    }

    /**
     * Ghi de display() cua lop cha: them cot dia hinh.
     *
     * @return dong thong tin day du de View in ra
     */
    @Override
    public String display() {
        return String.format(Message.ROW_FORMAT_EAST_ASIA,
                countryCode, countryName, totalArea, countryTerrain);
    }
}
