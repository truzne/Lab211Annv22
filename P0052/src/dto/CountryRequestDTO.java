package dto;

/**
 * DTO chieu DI: du lieu mot quoc gia nguoi dung nhap (Main -> Controller -> Service).
 */
public class CountryRequestDTO {

    // Ma quoc gia
    private String countryCode;

    // Ten quoc gia
    private String countryName;

    // Tong dien tich
    private float totalArea;

    // Dia hinh
    private String countryTerrain;

    /**
     * Tao DTO rong (chuan JavaBean).
     */
    public CountryRequestDTO() {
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
     * @param newCode ma quoc gia moi
     */
    public void setCountryCode(String newCode) {
        this.countryCode = newCode;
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
     * @param newName ten quoc gia moi
     */
    public void setCountryName(String newName) {
        this.countryName = newName;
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
     * @param newArea tong dien tich moi
     */
    public void setTotalArea(float newArea) {
        this.totalArea = newArea;
    }

    /**
     * Lay dia hinh.
     *
     * @return dia hinh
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
}
