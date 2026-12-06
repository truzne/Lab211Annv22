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

    // Lay dia hinh
    public String getCountryTerrain() {
        return countryTerrain;
    }

    // Gan dia hinh
    public void setCountryTerrain(String newTerrain) {
        this.countryTerrain = newTerrain;
    }
}
