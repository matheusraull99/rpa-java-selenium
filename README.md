# RPA Java + Selenium WebDriver

Framework RPA em **Java 21 + Selenium 4** — combinação ainda dominante em automações **bancárias, seguros e telecom** no Brasil. Não é o framework mais moderno, mas é o que roda em produção há 10+ anos com SLA contratual.

## Por que Java + Selenium (e não Playwright)

- **Empresas legadas**: o time já tem Maven, JUnit, Jenkins, JaCoCo — onboarding zero
- **Selenium Grid**: distribui execução em N nós sem precisar reinventar
- **JVM em servidor sem internet**: ambientes air-gapped instalam offline mais facilmente
- **Tooling de UI**: Selenium IDE pra QA não-dev gravar scripts

Sabendo das limitações:

- Sem `auto-wait` real → precisa `WebDriverWait` em **toda** ação
- Mais verboso que Playwright
- Browser drivers (chromedriver) precisam manter versão sincronizada com Chrome

## Stack

- Java 21 LTS
- Selenium 4.20+ (BiDi, novo protocol)
- WebDriverManager (resolve chromedriver automaticamente)
- TestNG ou JUnit 5 (escolhi JUnit 5)
- SLF4J + Logback (logs JSON)
- Maven (build)
- AssertJ (testes fluentes)

## Como rodar

```bash
mvn clean install
mvn exec:java -Dexec.mainClass="com.rpa.bots.ExemploLogin"
mvn test
```

## Estrutura

```
src/main/java/com/rpa/
├── core/
│   ├── BrowserFactory.java
│   ├── Healing.java          locateAny — fallback de seletor
│   ├── WaitHelpers.java      Wraps WebDriverWait pra ficar legível
│   └── Observability.java    Screenshot em falha
├── pages/
│   ├── BasePage.java
│   └── LoginPage.java
└── bots/
    └── ExemploLogin.java
src/test/java/com/rpa/
└── HealingTest.java
```

## Healing em Java

```java
WebElement btn = Healing.locateAny(driver,
    By.id("login-btn-v2"),
    By.cssSelector("[data-test='login']"),
    By.xpath("//button[text()='Entrar']")
);
btn.click();
```

Mesma semântica do Python/.NET — só muda a sintaxe.

## Wait padrão (sempre)

```java
// nunca driver.findElement() direto
WebElement input = WaitHelpers.untilVisible(driver, By.id("password"), 10);
input.sendKeys(senha);
```

Em Selenium, esquecer o `WebDriverWait` é a **causa #1** de flakiness em produção.

## Selenium Grid (modo distribuído)

```bash
# Hub
java -jar selenium-server.jar hub
# Node Chrome
java -jar selenium-server.jar node --detect-drivers true
```

E no código:

```java
RemoteWebDriver driver = new RemoteWebDriver(
    new URL("http://grid:4444/wd/hub"),
    new ChromeOptions()
);
```

Roda 50 bots em paralelo em 10 máquinas sem mudar o código do bot.

## Decisões técnicas

- **Java 21 LTS**: virtual threads (Project Loom) pra concorrência leve sem reactive
- **WebDriverManager**: nunca mais "chromedriver version mismatch"
- **Logback JSON encoder**: `logstash-logback-encoder` joga JSON pro ELK direto
- **Page Object Pattern**: padrão da casa em Selenium — separa locator de ação
