package comp74.nation_db.services;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import comp74.nation_db.model.dto.CityDTO;
import comp74.nation_db.model.entities.City;
import comp74.nation_db.model.entities.Country;
import comp74.nation_db.model.repos.CityRepo;
import comp74.nation_db.model.repos.CountryRepo;

@Service
public class CityService {

    CityRepo cityRepo;
    CountryRepo countryRepo;

    public CityService(CityRepo cityRepo, CountryRepo countryRepo) {
        this.cityRepo = cityRepo;
        this.countryRepo = countryRepo;
    }

    public City testPostCity() {
        City newCity = null;
        Optional<Country> countryOpt = countryRepo.findByName("Canada");
        if (countryOpt.isPresent()) {
            Country country = countryOpt.get();
            City kingston = new City(1,"Kingston", 120000, "Ontario", country);
            newCity = cityRepo.save(kingston);
        }
        return newCity;
    }

    public City postCityDTO(CityDTO cityDTO) {  
        City savedCity = null;

        Optional<Country> countryOpt = countryRepo.findByName(cityDTO.getCountry());
        if (countryOpt.isPresent()) {
            String cityName = cityDTO.getCityName();
            Integer population = cityDTO.getPopulation();
            String province = cityDTO.getProvince();
            Country country = countryOpt.get();

            City newCity = new City( null , cityName, population, province, country);
            savedCity = cityRepo.save(newCity);
        }
        return savedCity;
    }

    public Page<City> findAllCities(int page, int size) {
      Pageable pageable = PageRequest.of(page, size);
        return cityRepo.findAll(pageable);
    }

    public City postCitytoCountry(City city, String countryName) {
        Optional<Country> countryOpt = countryRepo.findByName(countryName);
        City newCity = null;
        if (countryOpt.isPresent()) {
            city.setCountry(countryOpt.get());
            newCity = cityRepo.save(city);
        }
        return newCity;
    }

    public Optional<City> findCityById(Integer id) {
        return cityRepo.findById(id);
    }
    
    
}
