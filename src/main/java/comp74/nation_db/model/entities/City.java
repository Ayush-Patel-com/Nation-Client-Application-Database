package comp74.nation_db.model.entities;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@NoArgsConstructor
public class City {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer cityId;
    String cityName;
    Integer population;
    String province;
    
    @ManyToOne
    @JoinColumn(name = "country_id", nullable = false)
    Country country;

    public City(Integer cityId,String cityName, Integer population, String province, Country country) {
        this.cityId = cityId;
        this.cityName = cityName;
        this.population = population;
        this.province = province;
        this.country = country;
    }
}
