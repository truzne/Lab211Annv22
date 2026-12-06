package dto;

/**
 * DTO chieu DI: du lieu mot quoc gia nguoi dung nhap (Main -> Controller -> Service).
 */
public class CountryRequestDTO {

    private String countryCode;
    private String countryName;
    private float totalArea;
    private String countryTerrain;

    // Tao DTO rong (chuan JavaBean)
    public CountryRequestDTO() {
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

    public String getCountryTerrain() {
        return countryTerrain;
    }

    public void setCountryTerrain(String newTerrain) {
        this.countryTerrain = newTerrain;
    }
}
