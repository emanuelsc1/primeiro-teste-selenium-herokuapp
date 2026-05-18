
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import static org.junit.jupiter.api.Assertions.*;

public class PrimeiroTesteSeleniumHerokuapp {

    private WebDriver driver;
    @BeforeEach
    void setup(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }
    @AfterEach
    void close(){
        driver.quit();
    }

    @Test
    void deveInformarNumero() throws InterruptedException {
        driver.get("https://the-internet.herokuapp.com/inputs?utm_source=chatgpt.com");

        WebElement number = driver.findElement(By.cssSelector("input[type='number']"));

        number.sendKeys("10");

        String valor = number.getAttribute("value");
//        String valor = number.getDomProperty("value");

        assertEquals("10", valor);

    }

    @Test
    void deveSelecionarOpcao() throws InterruptedException {
        driver.get("https://the-internet.herokuapp.com/dropdown?utm_source=chatgpt.com");

        WebElement dropdown = driver.findElement(By.id("dropdown"));

        Select select = new Select(dropdown);
        select.selectByValue("1");
        WebElement selecionada = select.getFirstSelectedOption();
        String texto = selecionada.getText();
        assertEquals("Option 1", texto);

        select.selectByValue("2");
        WebElement selecionada2 = select.getFirstSelectedOption();
        String texto2 = selecionada2.getText();
        assertEquals("Option 2", texto2);

    }

    @Test
    void validarForgotPassword() throws InterruptedException {
        driver.get("https://the-internet.herokuapp.com/forgot_password?utm_source=chatgpt.com");

        WebElement email = driver.findElement(By.id("email"));

        email.sendKeys("teste@gmail.com");

        WebElement recuperarSenha = driver.findElement(By.cssSelector("button[type='submit']"));

        recuperarSenha.click();



        assertEquals(
                "https://the-internet.herokuapp.com/forgot_password",
                driver.getCurrentUrl()
        );


        WebElement mensagem = driver.findElement(By.tagName("h1"));
        String texto = mensagem.getText();

        assertEquals("Internal Server Error", texto);

    }
}
