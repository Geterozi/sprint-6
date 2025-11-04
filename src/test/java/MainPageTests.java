import org.example.BrowserExtension;
import org.example.main_order_page.MainPage;
import org.example.steps.Steps;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainPageTests {

    @RegisterExtension
    public BrowserExtension browserExtension = new BrowserExtension();

    @ParameterizedTest
    @MethodSource("faqData")
    public void testFAQAnswers(String expectedResult, int number, boolean hasChild) {

        MainPage mainPage = new MainPage();
        Steps steps = new Steps(browserExtension.getWebDriver());

        steps.open(mainPage.getUrl())
                .click(mainPage.chevronById(number))
                .waitUntilVisible(mainPage.answerById(number, hasChild)); // без ожидания тесты проходили нестабильно

        assertTrue(steps.assertEqualsStrings(expectedResult, mainPage.answerById(number, hasChild)));
    }

    private static Stream<Arguments> faqData() {
        return Stream.of(
                Arguments.of("Сутки — 400 рублей. Оплата курьеру — наличными или картой.", 0, false),
                Arguments.of("Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим.", 1, false),
                Arguments.of("Допустим, вы оформляете заказ на 8 мая. Мы привозим самокат 8 мая в течение дня. Отсчёт времени аренды начинается с момента, когда вы оплатите заказ курьеру. Если мы привезли самокат 8 мая в 20:30, суточная аренда закончится 9 мая в 20:30.", 2, false),
                Arguments.of("Только начиная с завтрашнего дня. Но скоро станем расторопнее.", 3, false),
                Arguments.of("Пока что нет! Но если что-то срочное — всегда можно позвонить в поддержку по красивому номеру 1010.", 4, true),
                Arguments.of("Самокат приезжает к вам с полной зарядкой. Этого хватает на восемь суток — даже если будете кататься без передышек и во сне. Зарядка не понадобится.", 5, false),
                Arguments.of("Да, пока самокат не привезли. Штрафа не будет, объяснительной записки тоже не попросим. Все же свои.", 6, true),
                Arguments.of("Да, обязательно. Всем самокатов! И Москве, и Московской области.", 7, true)
        );
    }


    @Test
    public void testScooterLogoRedirectsToMainPage() {

        MainPage mainPage = new MainPage();
        Steps steps = new Steps(browserExtension.getWebDriver());

        steps.open(mainPage.getUrl())
                .click(mainPage.getButtonMakeOrderHeader())
                .click(mainPage.getLogoScooter());

        assertTrue(steps.assertEqualsStrings("https://qa-scooter.praktikum-services.ru/", steps.getCurrentUrl()), "Переход произошел на " + steps.getCurrentUrl() + ", а ожидался переход на корневую страницу");
    }

    @Test
    public void testYandexLogoRedirectsToYandexPage() {

        MainPage mainPage = new MainPage();
        Steps steps = new Steps(browserExtension.getWebDriver());

        steps.open(mainPage.getUrl())
                .click(mainPage.getLogoYandex())
                .switchToWindow(1);

        assertTrue(steps.assertEqualsStrings("https://dzen.ru/?yredirect=true", steps.getCurrentUrl()), "Переход произошел на " + steps.getCurrentUrl() + ", а ожидалось на https://dzen.ru/?yredirect=true");
    }


}