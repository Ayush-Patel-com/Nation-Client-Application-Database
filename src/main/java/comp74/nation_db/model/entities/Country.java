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
@Table(name = "countries")
public class Country {

    @Id
    @Column(name = "country_id")
    Integer Id;

    // @Column(name = "national_day", nullable = true)
    // LocalDate national_day;
    String name;

}
