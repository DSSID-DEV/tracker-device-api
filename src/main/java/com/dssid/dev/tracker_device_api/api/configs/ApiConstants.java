package com.dssid.dev.tracker_device_api.api.configs;

import java.util.List;

public class ApiConstants {

    public static final String CLIENT_ID = "Client-id";
    public static final String REFLESH_TOKEN = "reflesh-token";
    public static final String CONTENT_TYPE = "Content-Type";
    public static final String AUTHORIZATION = "Authorizatione";
    private static final String CLIENT_ID_ANDROID = "app-android-tracker-device";
    private static final String CLIENT_ID_WEB_APP_TRACKER_DEVICE = "appWeb-tracker-device";
    public static final String CLIENTE_INVALIDO_OU_NAO_ENVIADO = "Cliente inválido ou não enviado";
    public static final List<String> METHODS = List.of("POST", "PUT", "GET", "DELETE", "PATHC", "OPTIONS");
    public static final List<String> ALLOWED_HEADERS = List.of(CONTENT_TYPE, AUTHORIZATION, CLIENT_ID);
    public static final List<String> CLIENT_VALIDOS = List.of(CLIENT_ID_ANDROID, CLIENT_ID_WEB_APP_TRACKER_DEVICE);

}
