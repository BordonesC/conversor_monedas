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
api.url=https://jsonplaceholder.typicode.com/posts

# Tipo de petición (GET o POST)
api.method=GET

# Parámetros adicionales si aplica (por ejemplo, en caso de POST)
api.body={"title":"foo","body":"bar","userId":1}
```

## Ejecución

1.  Clonar el repositorio:

    ``` bash
    git clone <url-del-repositorio>
    cd <nombre-del-repositorio>
    ```

2.  Copiar el archivo de ejemplo:

    ``` bash
    cp config.properties.example config.properties
    ```

3.  Configurar los valores según tus necesidades editando
    `config.properties`.

4.  Compilar y ejecutar el proyecto:

    ``` bash
    javac -d out src/main/java/com/example/http/HttpClientExample.java
    java -cp out com.example.http.HttpClientExample
    ```