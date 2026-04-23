package comp74.nation_db.services;

import java.util.List;
import org.springframework.stereotype.Service;
import comp74.nation_db.model.entities.Continent;
import comp74.nation_db.model.entities.Country;
import comp74.nation_db.model.entities.Region;
import comp74.nation_db.model.repos.ContinentRepo;
import comp74.nation_db.model.repos.CountryRepo;
import comp74.nation_db.model.repos.RegionRepo;

@Service
public class Nationservice {

    ContinentRepo continentRepo;
    RegionRepo regionRepo;
    CountryRepo countryRepo;

    public Nationservice(ContinentRepo continentRepo, RegionRepo regionRepo, CountryRepo countryRepo) {
        this.continentRepo = continentRepo;
        this.regionRepo = regionRepo;
        this.countryRepo = countryRepo;
    }

    public Continent findContinentByName(String name) {
        System.err.println(">>> Service finding " + name);
        return continentRepo.findByName(name);
    }

    public List<Region> findAllRegionsByContinent(String name) {

        Continent continent = continentRepo.findByName(name);
        List<Region> regions = regionRepo.findByContinents(continent);
        return regions;

    }

    public List<Continent> findAllContinents() {
        System.err.println(">>> Service finding continents");
        return continentRepo.findAll();
    }

    public List<Region> findAllRegions() {
        System.err.println(">>> Service finding regions");
        return regionRepo.findAll();
    }

    public List<Country> findAllCountries() {
        return countryRepo.findAll();
    }

}
