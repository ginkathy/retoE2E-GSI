# Proyecto de Automatización E2E - SauceDemo

Proyecto de automatización de pruebas end-to-end para la aplicación SauceDemo utilizando Serenity BDD, Cucumber y Selenium WebDriver.

## Tecnologías Utilizadas

* Java 11
* Gradle - Gestión de dependencias y construcción
* Serenity BDD 3.9.8 - Framework de automatización
* Cucumber - BDD (Behavior Driven Development)
* Selenium WebDriver 4.13.0 - Automatización de navegadores
* WebDriverManager 5.6.4 - Descarga automática del driver de Chrome
* JUnit 4.13.2 - Framework de pruebas
* Chrome - Navegador para ejecución de pruebas

## Estructura del Proyecto

src/
├── main/java/
│   ├── driver/         # ChromeDriverProvider personalizado
│   ├── task/           # Clases de pasos de automatización
│   └── ui/             # Page Objects y localizadores
└── test/
    ├── java/
    │   ├── runners/         # Runners de Cucumber
    │   └── stepdefinitions/ # Definiciones de pasos
    └── resources/
        ├── features/        # Archivos .feature de Cucumber
        ├── logback-test.xml # Configuración de logging
        ├── serenity.conf    # Configuración de Serenity
        └── serenity.properties

## Configuración

### Prerrequisitos

* Java 11 o superior
* Chrome instalado
* Gradle (incluido wrapper)

### Instalación

1. Descargar e instalar Java SE Development Kit 11 (https://www.oracle.com/java/technologies/javase/jdk11-archive-downloads.html).
2. Descargar el binario de Gradle 7.6.1  (https://gradle.org/next-steps/?version=7.6.1&format=bin).
3. Descomprimir Gradle y ubicarlo en:
   C:\Program Files\Gradle\gradle-7.6.1
4. Configurar las variables de entorno:
   * JAVA_HOME = C:\Program Files\Java\jdk-11
   * GRADLE_HOME = C:\Program Files\Gradle\gradle-7.6.1
   * Agregar al PATH: %JAVA_HOME%\bin y %GRADLE_HOME%\bin
5. Clonar el repositorio o descomprimir el archivo .zip.
6. Ejecutar: `./gradlew build`

Se recomienda utilizar IntelliJ IDEA con los plugins:

* Cucumber for Java
* Gherkin

El ChromeDriver se descarga automáticamente mediante WebDriverManager, por lo que no es necesario instalarlo manualmente.

## Ejecución de Pruebas

### Ejecutar todas las pruebas
```bash
./gradlew test
```

### Ejecutar pruebas específicas
```bash
./gradlew test --tests "RunnerWebSauceDemo"
```

### Generar reportes
```bash
./gradlew test aggregate
```

Los reportes se generan en: `target/site/serenity/index.html`

## Escenarios de Prueba

### Feature: Compra

* Escenario: Realizar compra de 2 artículos.
* Datos de prueba: Múltiples combinaciones de productos y datos de usuario.
* Validaciones: Login, agregar productos, checkout y confirmación de orden.

## Configuración del Navegador

El proyecto usa Chrome con las siguientes características:

* Descarga automática del ChromeDriver mediante WebDriverManager.
* Driver personalizado implementado mediante ChromeDriverProvider.
* Deshabilitación del administrador de contraseñas de Chrome para evitar ventanas emergentes.
* Ventana maximizada al iniciar la ejecución.

## Estructura de Clases

### UI - Page Objects

* LoginPage - Localizadores de la página de login.
* ProductsPage - Localizadores de la página de productos.
* CarPage - Localizadores del carrito y checkout.

### Driver

* ChromeDriverProvider - Configuración personalizada del navegador Chrome.

### Task

* LoginSteps - Acciones relacionadas con autenticación.
* ProductsSteps - Acciones relacionadas con productos y flujo de compra.

### Step Definitions

* LoginStepsDef - Definiciones de pasos de login.
* ProductsStepsDef - Definiciones de pasos de compra.

## Reportes

Serenity BDD genera reportes detallados que incluyen:

* Screenshots automáticos por acción.
* Logs de ejecución.
* Resultados por escenario.
* Evidencias completas de cada paso ejecutado.