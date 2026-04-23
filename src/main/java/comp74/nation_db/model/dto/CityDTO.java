package comp74.nation_db.model.dto;

import lombok.Data;

@Data
public class CityDTO {
    Integer cityId;
    String cityName;
    Integer population;
    String province;
    String country;

    public CityDTO(Integer cityId ,String cityName, Integer population, String province, String country) {
        this.cityId = cityId;
        this.cityName = cityName;
        this.population = population;
        this.country = country;
        this.province = province;
    }

}
