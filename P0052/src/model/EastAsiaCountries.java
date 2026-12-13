package model;

import constants.Message;

/**
 * Entity quoc gia Dong A: ke thua Country, them dia hinh.
 */
public class EastAsiaCountries extends Country {

    private String countryTerrain;

    public EastAsiaCountries(String initialCode, String initialName, float initialArea,
            String initialTerrain) {
        super(initialCode, initialName, initialArea);
        this.countryTerrain = initialTerrain;
    }

    public String getCountryTerrain() {
        return countryTerrain;
    }

    public void setCountryTerrain(String countryTerrain) {
        this.countryTerrain = countryTerrain;
    }

    // Ghi de display() cua lop cha: them cot dia hinh
    @Override
    public String display() {
        return String.format(Message.ROW_FORMAT_EAST_ASIA,
                countryCode, countryName, totalArea, countryTerrain);
    }
}
