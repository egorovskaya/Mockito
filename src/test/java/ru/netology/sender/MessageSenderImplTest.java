package ru.netology.sender;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.Mock;
import org.mockito.Mockito;

import ru.netology.entity.Country;
import ru.netology.entity.Location;
import ru.netology.geo.GeoServiceImpl;
import ru.netology.i18n.LocalizationServiceImpl;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static ru.netology.sender.MessageSenderImpl.IP_ADDRESS_HEADER;

class MessageSenderImplTest {



    @ParameterizedTest(name = "Сообщение для адреса {1}, {2}, {3}, {4}")

    @CsvSource({
            "172.0.32.11, Moscow, RUSSIA, Lenina, 15, Добро пожаловать",
            "96.44.183.149, New York, USA, 10th Avenue, 32, Welcome",
            "172.146.64.13, Moscow, RUSSIA, null, 0, Добро пожаловать",
            "96.98.211.55, New York, USA, null,  0, Welcome"
    })

    void givenGeo_whenSend(String ip, String city, Country country, String street, int building, String expectedResult) {
        Location location = new Location(city, country, street, building);

        GeoServiceImpl geoService = Mockito.mock(GeoServiceImpl.class);
        Mockito.when(geoService.byIp(Mockito.any())).thenReturn(location);

        LocalizationServiceImpl localizationService = Mockito.mock(LocalizationServiceImpl.class);
        Mockito.when(localizationService.locale(country)).thenReturn(expectedResult);



        Map<String, String> headers = new HashMap<>();
        headers.put(IP_ADDRESS_HEADER, ip);
        MessageSenderImpl messageSender = new MessageSenderImpl(geoService, localizationService);
        String result = messageSender.send(headers);

        Assertions.assertEquals(expectedResult, result);
    }
}