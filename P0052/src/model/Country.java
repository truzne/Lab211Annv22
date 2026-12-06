package model;

import constants.Message;

/**
 * Entity (thuc the) quoc gia - lop cha cua EastAsiaCountries.
 * Trach nhiem duy nhat (SRP): giu thong tin chung cua mot quoc gia
 * (ma, ten, tong dien tich) va tu in ra mot dong cua minh.
 * Luu y: ham display() nam o Model vi de bai P0052 bat buoc; View chi goi
 * ham nay, khong tu dinh dang dong. Model khong validate, khong chua nghiep vu.
 */
public class Country {

    // Ma quoc gia
    protected String countryCode;
    // Ten quoc gia
    protected String countryName;
    // Tong dien tich
    protected float totalArea;

    /**
     * Constructor khong tham so (chuan JavaBean).
     */
    public Country() {
    }

    /**
     * Constructor day du tham so.
     *
     * @param countryCode ma quoc gia
     * @param countryName ten quoc gia
     * @param totalArea   tong dien tich
     */
    public Country(String countryCode, String countryName, float totalArea) {
        this.countryCode = countryCode;
        this.countryName = countryName;
        this.totalArea = totalArea;
    }

    /**
     * Lay ma quoc gia.
     *
     * @return ma quoc gia
     */
    public String getCountryCode() {
        return countryCode;
    }

    /**
     * Gan ma quoc gia.
     *
     * @param countryCode ma quoc gia moi
     */
    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }

    /**
     * Lay ten quoc gia.
     *
     * @return ten quoc gia
     */
    public String getCountryName() {
        return countryName;
    }

    /**
     * Gan ten quoc gia.
     *
     * @param countryName ten quoc gia moi
     */
    public void setCountryName(String countryName) {
        this.countryName = countryName;
    }

    /**
     * Lay tong dien tich.
     *
     * @return tong dien tich
     */
    public float getTotalArea() {
        return totalArea;
    }

    /**
     * Gan tong dien tich.
     *
     * @param totalArea tong dien tich moi
     */
    public void setTotalArea(float totalArea) {
        this.totalArea = totalArea;
    }

    /**
     * Hien thi thong tin cua mot quoc gia tren mot dong (ma, ten, dien tich).
     */
    public void display() {
        System.out.printf(Message.ROW_FORMAT_COUNTRY, countryCode, countryName, totalArea);
    }
}
