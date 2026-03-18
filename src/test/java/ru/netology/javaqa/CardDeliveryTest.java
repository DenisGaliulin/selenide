package ru.netology.javaqa;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Keys;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class CardDeliveryTest {

    private String generateDate(int daysToAdd) {
        return LocalDate.now()
                .plusDays(daysToAdd)
                .format(DateTimeFormatter.ofPattern("dd.MM.yyyy"));
    }

    @Test
    void shouldSendValidForm() {
        String generateDate = generateDate(5);

        Selenide.open("http://localhost:9999");
        $("[data-test-id=city] input").setValue("Челябинск");
        $("[data-test-id=date] input").press(Keys.chord(Keys.LEFT_CONTROL, "a"), Keys.DELETE).setValue(generateDate);
        $("[data-test-id=name] input").setValue("Василий Иванов");
        $("[data-test-id=phone] input").setValue("+79999999999");
        $$("[data-test-id=agreement] .checkbox__text").find(Condition.text("Я соглашаюсь с условиями обработки и использования моих персональных данных")).click();
        $$("button").find(Condition.text("Забронировать")).click();
        $("[data-test-id=notification]").shouldHave(Condition.text("Успешно! Встреча успешно забронирована на " + generateDate), Duration.ofSeconds(15)).shouldBe(Condition.visible);

    }
}
