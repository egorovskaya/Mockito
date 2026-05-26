package ru.netology.geo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import ru.netology.entity.Country;
import ru.netology.entity.Location;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.junit.jupiter.api.Assertions.*;

class GeoServiceImplTest {

    @BeforeEach
    void setUp() {
    }

    @ParameterizedTest(name = "Установить локализацию по IP {0}")
    @CsvSource({
            "172.0.32.11, Moscow, RUSSIA, Lenina, 15",
            "96.44.183.149, New York, USA, 10th Avenue, 32",
            "172.146.64.13, Moscow, RUSSIA, null, 0",
            "96.98.211.55, New York, USA, null,  0"
    })
    @DisplayName("Установить локацию по IP")
    void givenIP_whenFindByIP_thenSetCorrectLocation(String ip, String city, Country country, String street, int builing) {
        //arranged
        GeoServiceImpl geoService = new GeoServiceImpl();
        Location expectedLocation = new Location(city, country, street, builing);

        //act
        Location location = geoService.byIp(ip);

        //assert
        assertThat(location.getCountry(), equalTo(expectedLocation.getCountry()));
        assertThat(location.getCity(), equalTo(expectedLocation.getCity()));
    }

    @Test
    @DisplayName("Не заполнены широта и долгота")
    void givenNotFilledLatitudeAndLongitude_whenByCoordinates_thenThrowRuntimeException() {
        GeoServiceImpl geoService = new GeoServiceImpl();

        assertThatThrownBy(() -> geoService.byCoordinates(33.87, 56.65))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Not implemented");
    }
}