package pl.edu.zut.spring_data.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import pl.edu.zut.spring_data.domain.Location;

import java.util.List;

@RepositoryRestResource
public interface LocationRepository extends JpaRepository<Location, Long> {

    List<Location> findByCountry(@Param("country") String country);

    Location findByCity(@Param("city") String city);
}
