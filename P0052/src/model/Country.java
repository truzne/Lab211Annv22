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

    // Lay ma quoc gia
    public String getCountryCode() {
        return countryCode;
    }

    // Gan ma quoc gia
    public void setCountryCode(String newCode) {
        this.countryCode = newCode;
    }

    // Lay ten quoc gia
    public String getCountryName() {
        return countryName;
    }

    // Gan ten quoc gia
    public void setCountryName(String newName) {
        this.countryName = newName;
    }

    // Lay tong dien tich
    public float getTotalArea() {
        return totalArea;
    }

    // Gan tong dien tich
    public void setTotalArea(float newArea) {
        this.totalArea = newArea;
    }

    // Tao chuoi thong tin cua mot quoc gia (ma, ten, dien tich)
    public String display() {
        return String.format(Message.ROW_FORMAT_COUNTRY, countryCode, countryName, totalArea);
    }
}
