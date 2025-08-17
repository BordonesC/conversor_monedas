# Conversor Divisas


Este proyecto es un ejemplo en **Java** que realiza peticiones HTTP
utilizando la clase `HttpRequest` y configuraciones externas mediante un
archivo `config.properties`.

## Estructura del proyecto

    ├── src/
    │   └── com.conversor/
    │       └── service/
    │           └── ExchangeRateService.java
    │       └── util
    │           └── Menu.java
    │       └── Main.java
    ├── config.properties.example
    ├── README.md


## Configuración

El archivo `config.properties.example` debe ser copiado y renombrado a
`config.properties`.\
En este archivo se definen los parámetros necesarios para ejecutar el
proyecto.

### Ejemplo de `config.properties.example`

``` properties
# URL base de la API
base_url=http:https://v6.exchangerate-api.com/v6/

#Key para uso de API
api_key= se reemplaza con la key correspondiente
```
