package comp74.nation_db.model.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@Table(name = "regions")
public class Region {

    @Id
    @Column(name = "region_id")
    Integer Id;

    String name;

    @ManyToOne
    @JoinColumn(name = "continent_id")
    Continent continents;

}
