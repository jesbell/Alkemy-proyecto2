package com.ejemplo;

import org.openqa.selenium.*;
import org.openqa.selenium.edge.EdgeDriver;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import java.io.File;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
    /*    WebDriver driver = new EdgeDriver();
        driver.get("https://www.google.com");
        driver.findElement(By.name("q")).sendKeys("Java Selenium");
        driver.findElement(By.name("q")).submit();*/

        WebDriver driver = new EdgeDriver();
        /*driver.get("https://demoqa.com/login");
        WebElement usuario = driver.findElement(By.id("userName")); // ID correcto
        WebElement clave = driver.findElement(By.id("password"));   // ID correcto
        usuario.sendKeys("miUsuario");
        clave.sendKeys("miClave123");
        driver.findElement(By.id("login")).click();*/

        driver.get("https://demoqa.com/text-box");

        // 2. Llenar los campos del formulario
        driver.findElement(By.id("userName")).sendKeys("Fernando Vera");
        driver.findElement(By.id("userEmail")).sendKeys("fernando@test.com");
        driver.findElement(By.id("currentAddress")).sendKeys("Calle Falsa 123");
        driver.findElement(By.id("permanentAddress")).sendKeys("Siempre Viva 742");

        // 3. Hacer clic en el botón de enviar
        driver.findElement(By.id("submit")).click();

        // 4. Tomar captura de pantalla del resultado
        TakesScreenshot ts = (TakesScreenshot) driver;
        File captura = ts.getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(captura, new File("formulario_resultado.png"));

        // 5. Cerrar el navegador
        driver.quit();


    }
}