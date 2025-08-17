package com.conversor.service;

import java.io.FileInputStream;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Properties;

public class ExchangeRateService {

    private static String API_KEY;
    private static final String BASE_URL = "https://v6.exchangerate-api.com/v6/";

    private final HttpClient client = HttpClient.newHttpClient();

    //carga API_KEY desde config.properties
    static {
        try {
            Properties props = new Properties();
            props.load(new FileInputStream("config.properties"));
            API_KEY = props.getProperty("api_key");
        } catch (IOException e) {
            System.out.println("Ha ocurrido un error en la validación de la key "+e);
        }
    }

    public boolean apiKeyDisponible() {
        return API_KEY != null && !API_KEY.isBlank();
    }

    public double convertir(String from, String to, double monto) {
        try {
            String urlStr = BASE_URL + API_KEY + "/latest/" + from;
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(urlStr))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 200) {
                return -1;
            }

            String body = response.body();

            String search = "\"" + to + "\":";
            int start = body.indexOf(search);
            if (start == -1) return -1;

            int fromIndex = start + search.length();
            int endIndex = body.indexOf(",", fromIndex);
            if (endIndex == -1) {
                endIndex = body.indexOf("}", fromIndex);
            }

            String valueStr = body.substring(fromIndex, endIndex).trim();
            double tasa = Double.parseDouble(valueStr);

            return monto * tasa;

        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }
}
