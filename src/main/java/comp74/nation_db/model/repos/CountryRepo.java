
package comp74.nation_db.model.repos;

import org.springframework.data.repository.ListCrudRepository;

import comp74.nation_db.model.entities.Country;
import java.util.Optional;


public interface CountryRepo extends ListCrudRepository<Country, Integer> {
    Optional<Country> findByName(String name);
}