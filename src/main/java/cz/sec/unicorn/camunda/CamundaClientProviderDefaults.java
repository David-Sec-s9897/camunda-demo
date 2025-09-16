package cz.sec.unicorn.camunda;

public class CamundaClientProviderDefaults {
    protected static final String GRPC_ADDR= "https://zeebe.tp-sta.com/";
    protected static final String REST_ADDR= "https://camunda.tp-sta.com/zeebe/";
    protected static final String CLIENT_AUTH_CLIENTID= "zeebe";
    protected static final String CLIENT_AUTH_CLIENTSECRET= "VeryLongString";
    protected static final String CLIENT_AUTH_AUDIENCE= "zebe-api";
    protected static final String CLIENT_AUTH_TOKEN_URL= "https://camunda.tp-sta.com/auth/realms/camunda-platform/protocol/openid-connect/token";
}
