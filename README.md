# Reto Serenity - Pruebas E2E

Proyecto de automatización de pruebas end-to-end implementado con Serenity BDD para la aplicación SauceDemo.

## Información General

- **Framework**: Serenity BDD 3.9.8
- **Tipo de Prueba**: Pruebas End-to-End
- **Aplicación Objetivo**: SauceDemo
- **Autor QA**: Ginger Sipion

## Estructura del Proyecto

```
E2E-GSI/
├── Archivos/           # Documentación técnica
│   ├── conclusiones.txt
│   └── README.txt
├── Proyecto/          # Código fuente del proyecto
│   └── serenityGSI-e2e/
└── Reportes/           # Reportes de ejecución
    └── report-serenity-gsi/
```

## Stack Tecnológico

- **Java 11**
- **Gradle** - Gestión de dependencias y construcción
- **Serenity BDD 3.9.8** - Framework de automatización
- **Cucumber** - BDD (Behavior Driven Development)
- **Selenium WebDriver 4.13.0** - Automatización de navegadores
- **WebDriverManager 5.6.4** - Descarga automática del driver de Chrome
- **JUnit 4.13.2** - Framework de pruebas
- **Chrome** - Navegador para ejecución de pruebas

## Escenarios de Prueba

### Feature: Compra
- **Escenario**: Realizar compra de 2 artículos
- **Datos de prueba**: Múltiples combinaciones de productos y datos de usuario
- **Validaciones**: Login, agregar productos, checkout y confirmación de orden

## Requisitos

- Java 11 o superior
- Chrome instalado
- Gradle (incluido wrapper)
- IntelliJ IDEA (recomendado)

## Ejecución

```bash
# Todas las pruebas
./gradlew test

# Pruebas específicas
./gradlew test --tests "RunnerWebSauceDemo"

# Generar reportes
./gradlew test aggregate
```

## Reportes

Los reportes detallados se generan en:
`target/site/serenity/index.html`

Incluyen:
- Screenshots automáticos
- Logs de ejecución detallados
- Métricas de cobertura
- Resultados por escenario