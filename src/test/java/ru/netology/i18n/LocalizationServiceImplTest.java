package ru.netology.i18n;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import ru.netology.entity.Country;

import static org.junit.jupiter.api.Assertions.*;

class LocalizationServiceImplTest {

    private LocalizationServiceImpl localizationService;

    @BeforeEach
    void setUp() {
        localizationService = new LocalizationServiceImpl();
    }

    @ParameterizedTest(name = "Сообщение для {0}")
    @CsvSource({
            "RUSSIA, Добро пожаловать",
            "GERMANY, Welcome",
            "USA, Welcome",
            "BRAZIL, Welcome"
    })

    @DisplayName("Корректное сообщение для заданной страны")
    void givenCountry_whenLocal_thenReturnCorrectText(Country country, String expectedText) {
        String expectedCountry = localizationService.locale(country);

        Assertions.assertEquals(expectedCountry, expectedText);
    }
}