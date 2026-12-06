package model;

import constants.Message;

/**
 * Entity quoc gia Dong A: ke thua Country, them dia hinh.
 */
public class EastAsiaCountries extends Country {

    private String countryTerrain;

    // Tao quoc gia Dong A, goi constructor lop cha cho 3 thuoc tinh chung
    public EastAsiaCountries(String initialCode, String initialName, float initialArea,
            String initialTerrain) {
        super(initialCode, initialName, initialArea);
        this.countryTerrain = initialTerrain;
    }

    // Lay dia hinh
    public String getCountryTerrain() {
        return countryTerrain;
    }

    // Gan dia hinh
    public void setCountryTerrain(String newTerrain) {
        this.countryTerrain = newTerrain;
    }

    // Ghi de display() cua lop cha: them cot dia hinh
    @Override
    public String display() {
        return String.format(Message.ROW_FORMAT_EAST_ASIA,
                countryCode, countryName, totalArea, countryTerrain);
    }
}
