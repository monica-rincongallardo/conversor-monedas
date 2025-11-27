# Conversor de Monedas 💰
Proyecto desarrollado en el curso de **Alura LATAM** como parte de un desafío práctico de Java: Programación Orientada a Objetos y consumo de APIs.

## Objetivo del proyecto
El objetivo principal es crear una aplicación de consola y eficiente en Java que permita a los usuarios realizar conversiones de moneda en tiempo real, utilizando datos de una API externa.

## Características
**Menú Interactivo:** Interfaz de consola simple con opciones numeradas para conversiones predefinidas.
* **Consumo de API:** Obtiene las tasas de cambio más recientes de la API **Exchange Rate** con una única consulta al inicio del programa, optimizando la eficiencia.
* **Cálculo Bidireccional:** Permite conversiones directas (USD $\rightarrow$ X) e inversas (X $\rightarrow$ USD) usando tasas almacenadas en memoria.
* **Historial de Conversiones:** Guarda y muestra el historial de todas las transacciones realizadas durante la sesión.
* **Marca de Tiempo:** Cada registro del historial incluye la fecha y hora exactas de la conversión (`java.time`).
* **POO y Servicios:** Estructura limpia y organizada con clases separadas para Modelos de Datos (`DTOs`), Servicios de API y Lógica Principal (`Principal`).

## Tecnologías y dependencias
Este proyecto requiere el siguiente entorno para su correcta ejecución:

| Componente | Versión Mínima | Uso |
| :--- | :--- | :--- |
| **Lenguaje** | **Java JDK 17** en adelante | Lógica principal y POO. |
| **Librería HTTP** | Integrada en JDK | Manejo de solicitudes web (`java.net.http`). |
| **Librería JSON** | **Gson 2.10.1** en adelante | Mapeo de la respuesta JSON de la API a objetos Java (DTOs). |
| **API Externa** | [Exchange Rate API](https://www.exchangerate-api.com/) | Fuente de datos para las tasas de cambio. |

---

## Instalación y uso
### 1. Clonar el respositorio
```bash 
git clone https://github.com/monica-rincongallardo/conversor-monedas
```

### 2. Configuración de la API Key
La aplicación requiere una clave (API Key) para acceder a los datos.
1. Obtén tu clave en el sitio web de Exchange Rate API.

2. Abre el archivo `ConsultaMoneda.java` (ubicado en `.../servicios/v).

3. Reemplaza `"API-KEY-AQUI"` con tu clave personal.

```bash
private static final String api_key = "API-KEY"; // Reemplazar aquí
```

### 3. Ejecución
1. Abre el proyecto en tu IDE (ej. IntelliJ IDEA).
2. Asegúrate que la librería **Gson** esté correctamente configurada en tu proyecto.
3. Ejecuta la clase principal: `Principal.java` (ubicada en `.../principal/`).

### 4. Cómo usar la aplicación
1. Al iniciar, el programa cargará las tasas de conversión.
2. Se mostrará el menú de 8 opciones.
3. Selecciona la opción del **1 al 6** e ingresa el valor a convertir.
4. Selecciona la opción **7** para ver el histprial de conversiones.
5. Selecciona la opción **8** para salir del programa.

## Estructura del proyecto
El proyecto sigue una estructura de paquetes basada en la separación de responsabilidades:
```text
src/
└── com.alurachallenge.conversor
    ├── modelos             # Modelos de datos (DTOs y estructuras)
    │   ├── Moneda.java
    │   └── RegistroConversion.java
    ├── servicios           # Lógica de conexión a servicios externos
    │   └── ConsultaMoneda.java
    └── principal           # Punto de entrada y control de flujo
        └── Principal.java
```

## Vista previa
Aquí puedes ver cómo luce y funciona la aplicación en la consola:

### Menú principal y opciones
![Menú Principal - Proyecto](assets/menu-principal.png)

### Ejemplo de conversión
![Ejemplo Conversión - Proyecto](assets/conversion-ejemplo.png)

### Ejemplo del histrial de conversiones
![Ejemplo Historial de Conversiones - Proyecto](assets/historial-ejemplo.png)

### Autora
Proyecto desarrollado por Mónica Rincón Gallardo Nava como parte de un deasfío del curso de **Alura LATAM**.