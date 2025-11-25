package pl.edu.zut.spring_data.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.format.annotation.DateTimeFormat;
import pl.edu.zut.spring_data.domain.Meteo;
import pl.edu.zut.spring_data.domain.Location;

import java.util.Date;
import java.util.List;

@RepositoryRestResource
public interface MeteoRepository extends JpaRepository<Meteo, Long> {

    List<Meteo> findByDateGreaterThanEqualAndLocation(
            @DateTimeFormat(pattern = "yyyy-MM-dd") @Param("date") Date date,
            @Param("location") Location location
    );
}
