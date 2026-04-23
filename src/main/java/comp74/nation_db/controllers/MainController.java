package comp74.nation_db.controllers;

import  org.springframework.data.domain.Page;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import comp74.nation_db.model.dto.CityDTO;
import comp74.nation_db.model.entities.City;
import comp74.nation_db.model.entities.Continent;
import comp74.nation_db.model.entities.Country;
import comp74.nation_db.model.entities.Region;
import comp74.nation_db.services.CityService;
import comp74.nation_db.services.Nationservice;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class MainController {

    private final Nationservice nationservice;
    private final CityService cityService;

    public MainController(Nationservice nationservice, CityService cityService) {
        this.nationservice = nationservice;
        this.cityService = cityService;
    }

    // Collections
    @GetMapping("/cities")
    public ResponseEntity<CollectionModel<EntityModel<City>>> getCities(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size) {
    
        Page<City> cityPage = cityService.findAllCities(page, size);
        List<EntityModel<City>> cities = cityPage.getContent().stream()
                .map(city -> EntityModel.of(city,
                        linkTo(methodOn(MainController.class).getCities(page, size)).withSelfRel(),
                        linkTo(methodOn(MainController.class).getCityById(city.getCityId())).withRel("city")))
                .collect(Collectors.toList());
    
        CollectionModel<EntityModel<City>> collectionModel = CollectionModel.of(cities);
        collectionModel.add(linkTo(methodOn(MainController.class).getCities(page, size)).withSelfRel());
    
        if (cityPage.hasPrevious()) {
            collectionModel.add(linkTo(methodOn(MainController.class).getCities(page - 1, size)).withRel("prev"));
        }
        if (cityPage.hasNext()) {
            collectionModel.add(linkTo(methodOn(MainController.class).getCities(page + 1, size)).withRel("next"));
        }
        if (!cityPage.isFirst()) {
            collectionModel.add(linkTo(methodOn(MainController.class).getCities(0, size)).withRel("first"));
        }
        if (cityPage.getTotalPages() > 0 && page < cityPage.getTotalPages() -1) {
            collectionModel.add(linkTo(methodOn(MainController.class).getCities(cityPage.getTotalPages() - 1, size)).withRel("last"));
        }
        return ResponseEntity.ok(collectionModel);
    }
    

    @GetMapping("/continents")
    public ResponseEntity<List<EntityModel<Continent>>> getContinents() {
        List<Continent> continents = nationservice.findAllContinents();
        List<EntityModel<Continent>> continentModels = continents.stream()
                .map(continent -> EntityModel.of(continent,
                        WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(MainController.class).getContinentByName(continent.getName())).withSelfRel(),
                        WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(MainController.class).getRegionsByContinent(continent.getName())).withRel("regions")))
                .collect(Collectors.toList());
        return ResponseEntity.ok(continentModels);
    }

    @GetMapping("/countries")
    public ResponseEntity<List<Country>> getCountries() {
        return ResponseEntity.ok().body(nationservice.findAllCountries());
    }

    @GetMapping("/regions")
    public ResponseEntity<List<Region>> getRegions() {
        return ResponseEntity.ok().body(nationservice.findAllRegions());
    }

    // Single Item
    @GetMapping("/continents/{name}")
    public ResponseEntity<Object> getContinentByName(@PathVariable String name) {
        Continent continent = nationservice.findContinentByName(name);
        if (continent == null)
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No such continent");
        else {
            EntityModel<Continent> continentModel = EntityModel.of(continent,
                    WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(MainController.class).getContinentByName(continent.getName())).withSelfRel(),
                    WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(MainController.class).getRegionsByContinent(continent.getName())).withRel("regions"));
            return ResponseEntity.ok(continentModel);
        }
    }

    @GetMapping("/continents/{continent}/regions")
    public ResponseEntity<?> getRegionsByContinent(@PathVariable String continent) {
        List<Region> regions = nationservice.findAllRegionsByContinent(continent);
        if (regions.isEmpty())
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No regions.  Check Continent name");
        else
            return ResponseEntity.ok(regions);
    }

    @GetMapping("/cities/{id}")
    public ResponseEntity<?> getCityById(@PathVariable Integer id) {
        Optional<City> cityOpt = cityService.findCityById(id);
        if (cityOpt.isPresent()) {
            City city = cityOpt.get();
            EntityModel<City> cityModel = EntityModel.of(city,
                    WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(MainController.class).getCityById(city.getCityId())).withSelfRel());
            return ResponseEntity.ok(cityModel);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("City not found");
        }
    }

    // Post a new City
    @PostMapping("/cities")
    public ResponseEntity<?> postCity(@RequestBody CityDTO cityDTO) {
        City newCity = cityService.postCityDTO(cityDTO);
        if (newCity == null)
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No such city");
        else {
            EntityModel<City> cityModel = EntityModel.of(newCity,
                    WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(MainController.class).getCityById(newCity.getCityId())).withSelfRel());
            return ResponseEntity.ok(cityModel);
        }
    }

    // Post City to Country collection
    @PostMapping("/countries/{country}")
    public ResponseEntity<?> postCityInCountry(@PathVariable String country, @RequestBody City city) {
        City newCity = cityService.postCitytoCountry(city, country);
        if (newCity == null)
            return ResponseEntity.notFound().build();
        else {
            EntityModel<City> cityModel = EntityModel.of(newCity,
                    WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(MainController.class).getCityById(newCity.getCityId())).withSelfRel());
            return ResponseEntity.ok(cityModel);
        }
    }
}
