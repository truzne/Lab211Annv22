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

    public Country() {
    }

    public Country(String initialCode, String initialName, float initialArea) {
        this.countryCode = initialCode;
        this.countryName = initialName;
        this.totalArea = initialArea;
    }

    public String getCountryCode() {
        return countryCode;
    }

    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }

    public String getCountryName() {
        return countryName;
    }

    public void setCountryName(String countryName) {
        this.countryName = countryName;
    }

    public float getTotalArea() {
        return totalArea;
    }

    public void setTotalArea(float totalArea) {
        this.totalArea = totalArea;
    }

    // Tao chuoi thong tin cua mot quoc gia (ma, ten, dien tich)
    public String display() {
        return String.format(Message.ROW_FORMAT_COUNTRY, countryCode, countryName, totalArea);
    }
}
