package ru.netology;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import ru.netology.entity.Country;
import ru.netology.entity.Location;
import ru.netology.sender.MessageSenderImpl;

import java.util.HashMap;
import java.util.Map;

import static ru.netology.sender.MessageSenderImpl.IP_ADDRESS_HEADER;

public class MessageSenderImplTest {
    @ParameterizedTest(name = "Сообщение для адреса {0}, {1}, {2}, {3}")

    @CsvSource({
            "Moscow, RUSSIA, Lenina, 15, Добро пожаловать",
            "New York, USA, 10th Avenue, 32, Welcome",
            "Moscow, RUSSIA, null, 0, Добро пожаловать",
            "New York, USA, null,  0, Welcome"
    })
    void givenAddress_whenSendMessage_thenReturnCorrectText(String city, Country country, String street, int building, String expectedResult) {

        Location location = new Location(city, country, street, building);
        GeoServiceMock geoService = new GeoServiceMock();
        geoService.setValue(location);

        LocalizationServiceMock localizationService = new LocalizationServiceMock();
        localizationService.setValue(expectedResult);

        Map<String, String> headers = new HashMap<>();
        headers.put(IP_ADDRESS_HEADER, "x-real-ip");
        MessageSenderImpl messageSender = new MessageSenderImpl(geoService, localizationService);
        String result = messageSender.send(headers);

        Assertions.assertEquals(expectedResult, result);
    }
}
