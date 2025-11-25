package pl.edu.zut.spring_data.domain;

import jakarta.persistence.*;
import java.util.Date;

@Entity
public class Meteo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Temporal(TemporalType.DATE)
    private Date date;

    private double temperature;

    @ManyToOne
    @JoinColumn(name = "location_id")
    private Location location;

    public Meteo() {}

    public Meteo(Date date, double temperature, Location location) {
        this.date = date;
        this.temperature = temperature;
        this.location = location;
    }

    public Long getId() {
        return id;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public double getTemperature() {
        return temperature;
    }

    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }
}
