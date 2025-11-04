import org.example.BrowserExtension;
import org.example.main_order_page.MainPage;
import org.example.main_order_page.OrderPage;
import org.example.steps.Steps;
import org.example.utils.Utils;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.openqa.selenium.By;


import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class OrderPageTests {
    @RegisterExtension
    public BrowserExtension browserExtension = new BrowserExtension();

    @ParameterizedTest
    @MethodSource("formData")
    public void testMakeOrder(By orderButton, String firstName, String secondName, String location, String phoneNumber) {

        MainPage mainPage = new MainPage();
        OrderPage orderPage = new OrderPage();
        Steps steps = new Steps(browserExtension.getWebDriver());

        steps.open(mainPage.getUrl())
                .click(orderButton)
                // заполнение первой формы заказа
                .inputTextField(orderPage.getFirstName(), firstName)
                .inputTextField(orderPage.getSecondName(), secondName)
                .inputTextField(orderPage.getLocation(), location)
                .click(orderPage.getMetroStation())
                .clickFirstChild(orderPage.getMetroStationList())
                .inputTextField(orderPage.getPhoneNumber(), phoneNumber)
                .click(orderPage.getButtonNext())
                // заполнение второй формы заказа
                .click(orderPage.getOrderDate())
                .click(orderPage.getTodayDateInDatepicker())
                .click(orderPage.getRentInterval())
                .clickFirstChild(orderPage.getIntervalList())
                .click(orderPage.getButtonMakeOrderForm())
                .click(orderPage.getButtonApprove());

        assertTrue(steps.isShown(orderPage.getOrderIsDone()), "Заказ не удалось оформить");

    }

    private static Stream<Arguments> formData() {
        MainPage mainPage = new MainPage();
        return Stream.of(
                Arguments.of(mainPage.getButtonMakeOrderBody(),"Павел", "Астахов", "Москва", Utils.randomPhoneNumber()),
                Arguments.of(mainPage.getButtonMakeOrderHeader(), "Валентина", "Толкунова", "Воронеж", Utils.randomPhoneNumber())
        );
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "   ", "123", "ABCDE", "э"})
    public void testFirstNameValidationText(String firstName) {
        MainPage mainPage = new MainPage();
        OrderPage orderPage = new OrderPage();
        Steps steps = new Steps(browserExtension.getWebDriver());

        steps.open(mainPage.getUrl())
                .click(mainPage.getButtonMakeOrderBody())
                .inputTextField(orderPage.getFirstName(), firstName)
                .click(orderPage.getSecondName());

        assertTrue(steps.assertEqualsStrings("Введите корректное имя", orderPage.getFirstNameValidationText()));
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "   ", "123", "ABCDE", "э"})
    public void testSecondNameValidationText(String secondName) {
        MainPage mainPage = new MainPage();
        OrderPage orderPage = new OrderPage();
        Steps steps = new Steps(browserExtension.getWebDriver());

        steps.open(mainPage.getUrl())
                .click(mainPage.getButtonMakeOrderBody())
                .inputTextField(orderPage.getSecondName(), secondName)
                .click(orderPage.getFirstName());

        assertTrue(steps.assertEqualsStrings("Введите корректную фамилию", orderPage.getSecondNameValidationText()));
    }

    @Test //  нет валидации на пустое обязательное поле Адреса
    public void testLocationValidationText() {
        MainPage mainPage = new MainPage();
        OrderPage orderPage = new OrderPage();
        Steps steps = new Steps(browserExtension.getWebDriver());

        steps.open(mainPage.getUrl())
                .click(mainPage.getButtonMakeOrderHeader())
                .inputTextField(orderPage.getFirstName(), Utils.randomRusString())
                .inputTextField(orderPage.getSecondName(), Utils.randomRusString())
                .inputTextField(orderPage.getLocation(), "")
                .click(orderPage.getMetroStation())
                .clickFirstChild(orderPage.getMetroStationList())
                .inputTextField(orderPage.getPhoneNumber(), Utils.randomPhoneNumber())
                .click(orderPage.getButtonNext());

        assertTrue(steps.assertEqualsStrings("Введите корректный адрес", orderPage.getLocationValidationText())); // Текст валидации предположительный, т.к. валидация этого поля не работает
    }


    @Test
    public void testMetroStationValidationText() {
        MainPage mainPage = new MainPage();
        OrderPage orderPage = new OrderPage();
        Steps steps = new Steps(browserExtension.getWebDriver());

        steps.open(mainPage.getUrl())
                .click(mainPage.getButtonMakeOrderHeader())
                .inputTextField(orderPage.getFirstName(), Utils.randomRusString())
                .inputTextField(orderPage.getSecondName(), Utils.randomRusString())
                .inputTextField(orderPage.getLocation(), Utils.randomRusString())
                .inputTextField(orderPage.getPhoneNumber(), Utils.randomPhoneNumber())
                .click(orderPage.getButtonNext());

        assertTrue(steps.assertEqualsStrings("Выберите станцию", orderPage.getMetroStationValidationText()));
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "   ", "123", "ээээээээээ", "01231231212", "8901234567", "890123456789", "8-999-999-12-12", "89ABCDEFGHJK"})

    public void testPhoneNumberValidationText(String phone) {
        MainPage mainPage = new MainPage();
        OrderPage orderPage = new OrderPage();
        Steps steps = new Steps(browserExtension.getWebDriver());

        steps.open(mainPage.getUrl())
                .click(mainPage.getButtonMakeOrderBody())
                .inputTextField(orderPage.getPhoneNumber(), phone)
                .click(orderPage.getFirstName());

        assertTrue(steps.assertEqualsStrings("Введите корректный номер", orderPage.getPhoneNumberValidationText()));
    }
}
