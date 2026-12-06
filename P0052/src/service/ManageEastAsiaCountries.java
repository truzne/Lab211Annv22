package service;

import constants.Constants;
import constants.Message;
import dto.CountryRequestDTO;
import dto.CountryResponseDTO;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import model.EastAsiaCountries;
import repository.CountryRepository;

/**
 * Service quan ly quoc gia Dong A (ten lop va 4 ten ham theo de P0052).
 * Xu ly nghiep vu, tim kiem, sap xep va doi qua lai giua DTO va Model.
 */
public class ManageEastAsiaCountries {

    // Repository luu quoc gia
    private final CountryRepository countryRepository;

    /**
     * Tao Service cung Repository cua no.
     */
    public ManageEastAsiaCountries() {
        this.countryRepository = new CountryRepository();
    }

    /**
     * Chuc nang 1: them mot quoc gia sau khi kiem tra nghiep vu.
     *
     * @param request thong tin quoc gia nguoi dung nhap
     * @throws Exception neu dien tich khong lon hon 0 hoac da du so quoc gia toi da
     */
    public void addCountryInformation(CountryRequestDTO request) throws Exception {
        // Dien tich phai lon hon 0 (so sanh dang nay cung loai bo NaN)
        if (!(request.getTotalArea() > 0)) {
            throw new Exception(Message.ERROR_AREA_POSITIVE);
        }

        // Da du so quoc gia toi da cua de bai
        if (countryRepository.findAll().size() >= Constants.MAX_COUNTRY) {
            throw new Exception(String.format(Message.ERROR_LIST_FULL, Constants.MAX_COUNTRY));
        }

        countryRepository.save(convertToEntity(request));
    }

    /**
     * Chuc nang 2: lay quoc gia vua nhap gan nhat.
     *
     * @return ResponseDTO chua thong tin quoc gia do
     * @throws Exception neu chua nhap quoc gia nao
     */
    public CountryResponseDTO getRecentlyEnteredInformation() throws Exception {
        List<EastAsiaCountries> countryList = countryRepository.findAll();
        List<EastAsiaCountries> recentList = new ArrayList<>();

        // Chua co du lieu -> bao loi
        if (countryList.isEmpty()) {
            throw new Exception(Message.ERROR_EMPTY_LIST);
        }

        recentList.add(countryList.get(countryList.size() - 1));
        return convertToResponse(recentList);
    }

    /**
     * Chuc nang 3: tim quoc gia co ten chua tu khoa (khong phan biet hoa/thuong).
     *
     * @param name tu khoa ten nguoi dung nhap
     * @return ResponseDTO chua cac quoc gia khop
     * @throws Exception neu khong tim thay quoc gia nao
     */
    public CountryResponseDTO searchInformationByName(String name) throws Exception {
        List<EastAsiaCountries> foundList = new ArrayList<>();
        String lowerName = name.toLowerCase();

        // Duyet tung quoc gia trong kho
        for (EastAsiaCountries country : countryRepository.findAll()) {
            // Ten chua tu khoa -> dua vao ket qua
            if (country.getCountryName().toLowerCase().contains(lowerName)) {
                foundList.add(country);
            }
        }

        // Khong co ket qua -> bao loi
        if (foundList.isEmpty()) {
            throw new Exception(Message.ERROR_NOT_FOUND);
        }

        return convertToResponse(foundList);
    }

    /**
     * Chuc nang 4: sap xep quoc gia theo ten tang dan (khong phan biet hoa/thuong).
     *
     * @return ResponseDTO chua cac quoc gia da sap xep
     * @throws Exception neu chua nhap quoc gia nao
     */
    public CountryResponseDTO sortInformationByAscendingOrder() throws Exception {
        List<EastAsiaCountries> countryList = countryRepository.findAll();

        // Chua co du lieu -> bao loi
        if (countryList.isEmpty()) {
            throw new Exception(Message.ERROR_EMPTY_LIST);
        }

        // Sap xep ban sao nen thu tu trong kho khong doi
        countryList.sort(Comparator.comparing(EastAsiaCountries::getCountryName,
                String.CASE_INSENSITIVE_ORDER));
        return convertToResponse(countryList);
    }

    /**
     * Doi RequestDTO thanh Entity de luu kho.
     *
     * @param request du lieu nguoi dung nhap
     * @return quoc gia tuong ung
     */
    private EastAsiaCountries convertToEntity(CountryRequestDTO request) {
        return new EastAsiaCountries(request.getCountryCode(), request.getCountryName(),
                request.getTotalArea(), request.getCountryTerrain());
    }

    /**
     * Doi danh sach Entity thanh ResponseDTO (moi quoc gia tu tao dong thong tin).
     *
     * @param countryList cac quoc gia can hien thi
     * @return ResponseDTO chua cac dong thong tin
     */
    private CountryResponseDTO convertToResponse(List<EastAsiaCountries> countryList) {
        CountryResponseDTO response = new CountryResponseDTO();
        List<String> countryInfoList = new ArrayList<>();

        // Moi quoc gia tao dong thong tin bang display()
        for (EastAsiaCountries country : countryList) {
            countryInfoList.add(country.display());
        }

        response.setCountryInfoList(countryInfoList);
        return response;
    }
}
