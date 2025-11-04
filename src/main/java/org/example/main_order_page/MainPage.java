package org.example.main_order_page;

import org.openqa.selenium.By;

public class Main_page {
    private final String url = "https://qa-scooter.praktikum-services.ru/";
    // Первая кнопка "Заказать" - в шапке сайта
    private final By buttonMakeOrderHeader = By.xpath(".//div[@class='Header_Nav__AGCXC']/button[text()='Заказать']");
    // Вторая кнопка "Заказать" - после "Как это работает"
    private final By buttonMakeOrderBody = By.xpath(".//div[@class='Home_FinishButton__1_cWm']/button[text()='Заказать']");

    // Лого Самоката
    private final By logoScooter = By.xpath(".//img[@alt='Scooter']/parent::a");
    // Лого Яндекса на странице Самоката
    private final By logoYandex = By.xpath(".//img[@alt='Yandex']/parent::a");

    public String getUrl() {
        return url;
    }

    public By getButtonMakeOrderHeader() {
        return buttonMakeOrderHeader;
    }

    public By getButtonMakeOrderBody() {
        return buttonMakeOrderBody;
    }

    public By getLogoScooter() {
        return logoScooter;
    }

    public By getLogoYandex() {
        return logoYandex;
    }

    public By chevronById(int number) {
        return By.id("accordion__heading-" + number);
    }

    public By answerById(int number, boolean hasChild) {
        By result;
        if (hasChild) {
            result = By.xpath(".//div[@id='accordion__panel-" + number + "']/*[1]");

        } else {
            result = By.id("accordion__panel-" + number);
        }
        return result;
    }
}
