package comp74.nation_db.model.repos;

import java.util.List;

import org.springframework.data.repository.ListCrudRepository;

import comp74.nation_db.model.entities.Continent;
import comp74.nation_db.model.entities.Region;

public interface RegionRepo extends ListCrudRepository<Region, Integer> {
    public List<Region> findByContinents(Continent continent);
}
