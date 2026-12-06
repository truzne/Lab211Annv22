package model;

import constants.Message;

/**
 * Entity quoc gia (lop cha): ma, ten, tong dien tich.
 * display() chi TRA VE chuoi de View in, Model khong tu in ra man hinh.
 */
public class Country {

    // Ma quoc gia
    protected String countryCode;

    // Ten quoc gia
    protected String countryName;

    // Tong dien tich
    protected float totalArea;

    // Tao quoc gia rong (chuan JavaBean)
    public Country() {
    }

    // Tao quoc gia day du thong tin
    public Country(String initialCode, String initialName, float initialArea) {
        this.countryCode = initialCode;
        this.countryName = initialName;
        this.totalArea = initialArea;
    }

    public String getCountryCode() {
        return countryCode;
    }

    public void setCountryCode(String newCode) {
        this.countryCode = newCode;
    }

    public String getCountryName() {
        return countryName;
    }

    public void setCountryName(String newName) {
        this.countryName = newName;
    }

    public float getTotalArea() {
        return totalArea;
    }

    public void setTotalArea(float newArea) {
        this.totalArea = newArea;
    }

    // Tao chuoi thong tin cua mot quoc gia (ma, ten, dien tich)
    public String display() {
        return String.format(Message.ROW_FORMAT_COUNTRY, countryCode, countryName, totalArea);
    }
}
