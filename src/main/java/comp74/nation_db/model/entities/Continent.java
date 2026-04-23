package comp74.nation_db.model.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@Table(name = "Continents")
public class Continent {

    @Id
    @Column(name = "continent_id")
    Integer id;

    String name;

}
