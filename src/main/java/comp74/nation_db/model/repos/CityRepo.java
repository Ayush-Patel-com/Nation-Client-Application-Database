package comp74.nation_db.model.repos;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import comp74.nation_db.model.entities.City;

public interface CityRepo extends PagingAndSortingRepository<City, Integer>, CrudRepository<City, Integer> {

}