package ru.netology;

import ru.netology.entity.Location;
import ru.netology.geo.GeoService;
import ru.netology.geo.GeoServiceImpl;

public class GeoServiceMock implements GeoService {
    private Location value;

    public Location byIp(String ip) {
        return value;
    }

    public void setValue(Location value) {
        this.value = value;
    }

    @Override
    public Location byCoordinates(double latitude, double longitude) {
        return null;
    }
}
