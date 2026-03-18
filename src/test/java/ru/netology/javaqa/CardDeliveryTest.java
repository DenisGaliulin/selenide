package ru.netology.javaqa;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.Test;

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
    void shouldTestV1() {
        String generateDate = generateDate(3);

        Selenide.open("http://localhost:9999");
        $("[data-test-id=city] .input__control").setValue("Челябинск");
        $("[data-test-id=date] .input__control").setValue(generateDate);
        $("[data-test-id=name] .input__control").setValue("Василий Иванов");
        $("[data-test-id=phone] .input__control").setValue("+79999999999");
        $$("[data-test-id=agreement] .checkbox__text").find(Condition.text("Я соглашаюсь с условиями обработки и использования моих персональных данных")).click();
        $$("button").find(Condition.text("Забронировать")).click();
        $("[data-test-id=notification]").shouldHave(Condition.text("Успешно!"), Duration.ofSeconds(15)).shouldBe(Condition.visible);

    }
}
