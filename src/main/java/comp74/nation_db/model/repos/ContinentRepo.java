package comp74.nation_db.model.repos;

import org.springframework.data.repository.ListCrudRepository;

import comp74.nation_db.model.entities.Continent;

public interface ContinentRepo extends ListCrudRepository<Continent, Integer> {

    Continent findByName(String name);

}
