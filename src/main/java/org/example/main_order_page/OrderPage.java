package org.example.main_order_page;

import org.openqa.selenium.By;

public class Order_page {
    // Поля для первой страницы формы заказа:
    // - Поле Имя
    By firstName = By.xpath(".//input[@placeholder='* Имя']");
    // Текст валидации для поля Имя
    By firstNameValidationText = By.xpath(".//div[text()='Введите корректное имя']");
    // - Поле Фамилия
    By secondName = By.xpath(".//input[@placeholder='* Фамилия']");
    // Текст валидации для поля Фамилия
    By secondNameValidationText = By.xpath(".//div[text()='Введите корректную фамилию']");
    // - Поле Адрес: куда привезти
    By location = By.xpath(".//input[@placeholder='* Адрес: куда привезти заказ']");
    // Текст валидации для поля Адрес: куда привезти (текст предположительный, т.к. валидация этого поля не работает)
    By locationValidationText = By.xpath(".//div[text()='Введите корректный адрес']");
    // - Поле Станция метро
    By metroStation = By.xpath(".//input[@placeholder='* Станция метро']");
    // Текст валидации для поля Станция метро
    By metroStationValidationText = By.xpath(".//div[text()='Выберите станцию']");
    // Список доступных для выбора станций метро
    By metroStationList = By.xpath(".//div[@class='select-search__select']");
    // - Поле Телефон
    By phoneNumber = By.xpath(".//input[@placeholder='* Телефон: на него позвонит курьер']");
    // Текст валидации для поля Телефон
    By phoneNumberValidationText = By.xpath(".//div[text()='Введите корректный номер']");

    // Кнопка "Далее" на первой странице заказа
    By buttonNext = By.xpath(".//button[text()='Далее']");

    // Обязательные поля для второй страницы формы заказа:
    // - Когда привезти самокат
    By orderDate = By.xpath(".//input[@placeholder='* Когда привезти самокат']");
    // Сегодняшний день в календаре
    By todayDateInDatepicker = By.xpath(".//div[contains(@class, 'react-datepicker__day--today')]");
    // - Срок аренды
    By rentInterval = By.xpath(".//div[@aria-haspopup='listbox']");
    // Список доступных сроков аренды
    By intervalList = By.xpath(".//div[@class='Dropdown-menu']");

    // Кнопка "Заказать" на второй странице формы
    By buttonMakeOrderForm = By.xpath(".//div[@class='Order_Buttons__1xGrp']/button[text()='Заказать']");
    // Кнопка подтверждения заказа
    By buttonApprove = By.xpath(".//button[text()='Да']");

    // Сообщение о том, что заказ оформлен
    By orderIsDone = By.xpath(".//div[text()='Заказ оформлен']");

    public By getFirstName() {
        return firstName;
    }

    public By getFirstNameValidationText() {
        return firstNameValidationText;
    }

    public By getSecondName() {
        return secondName;
    }

    public By getSecondNameValidationText() {
        return secondNameValidationText;
    }

    public By getLocation() {
        return location;
    }

    public By getLocationValidationText() {
        return locationValidationText;
    }

    public By getMetroStation() {
        return metroStation;
    }

    public By getMetroStationValidationText() {
        return metroStationValidationText;
    }

    public By getMetroStationList() {
        return metroStationList;
    }

    public By getPhoneNumber() {
        return phoneNumber;
    }

    public By getPhoneNumberValidationText() {
        return phoneNumberValidationText;
    }

    public By getButtonNext() {
        return buttonNext;
    }

    public By getOrderDate() {
        return orderDate;
    }

    public By getTodayDateInDatepicker() {
        return todayDateInDatepicker;
    }

    public By getRentInterval() {
        return rentInterval;
    }

    public By getIntervalList() {
        return intervalList;
    }

    public By getButtonMakeOrderForm() {
        return buttonMakeOrderForm;
    }

    public By getButtonApprove() {
        return buttonApprove;
    }

    public By getOrderIsDone() {
        return orderIsDone;
    }
}
