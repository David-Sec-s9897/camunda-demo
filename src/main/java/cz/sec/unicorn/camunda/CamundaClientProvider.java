package cz.sec.unicorn.camunda;

import cz.sec.unicorn.camunda.mapper.ObjectMapperProvider;
import io.camunda.client.CamundaClient;
import io.camunda.client.CredentialsProvider;
import io.camunda.client.impl.CamundaObjectMapper;
import io.camunda.client.impl.NoopCredentialsProvider;

import java.net.URI;
import java.util.function.Function;

import static java.util.Optional.ofNullable;

public class CamundaClientProvider extends CamundaClientProviderDefaults {

    private static String envOrDefault(String envVar, String defaultValue) {
        return ofNullable(System.getenv(envVar)).orElse(defaultValue);
    }

    private static <T> T envOrDefault(String envVar, T defaultValue, Function<String, T> converter) {
        return ofNullable(System.getenv(envVar)).map(converter).orElse(defaultValue);
    }

    public static CamundaClient createCamundaClient(AuthMethod authMethod) {
        final URI CAMUNDA_CLIENT_ZEEBE_GRPCADDRESS =
                envOrDefault("CAMUNDA_CLIENT_ZEEBE_GRPCADDRESS", URI.create(GRPC_ADDR), URI::create);
        final URI CAMUNDA_CLIENT_ZEEBE_RESTADDRESS =
                envOrDefault("CAMUNDA_CLIENT_ZEEBE_RESTADDRESS", URI.create(REST_ADDR), URI::create);
        final String CAMUNDA_CLIENT_AUTH_CLIENTID =
                envOrDefault("CAMUNDA_CLIENT_AUTH_CLIENTID", CLIENT_AUTH_CLIENTID);
        final String CAMUNDA_CLIENT_AUTH_CLIENTSECRET =
                envOrDefault("CAMUNDA_CLIENT_AUTH_CLIENTSECRET", CLIENT_AUTH_CLIENTSECRET);
        final String CAMUNDA_CLIENT_AUTH_AUDIENCE =
                envOrDefault("CAMUNDA_CLIENT_AUTH_AUDIENCE", CLIENT_AUTH_AUDIENCE);
        final String CAMUNDA_CLIENT_AUTH_TOKENURL =
                envOrDefault("CAMUNDA_CLIENT_AUTH_TOKENURL", CLIENT_AUTH_TOKEN_URL);
        CredentialsProvider provider =
                switch (authMethod) {
                    case OIDC -> CredentialsProvider.newCredentialsProviderBuilder()
                            .clientId(CAMUNDA_CLIENT_AUTH_CLIENTID)
                            .clientSecret(CAMUNDA_CLIENT_AUTH_CLIENTSECRET)
                            .audience(CAMUNDA_CLIENT_AUTH_AUDIENCE)
                            .authorizationServerUrl(CAMUNDA_CLIENT_AUTH_TOKENURL)
                            .build();
                    case NONE -> new NoopCredentialsProvider();
                };
        return CamundaClient.newClientBuilder()
                .withJsonMapper(new CamundaObjectMapper(ObjectMapperProvider.createObjectMapper()))
                //.grpcAddress(CAMUNDA_CLIENT_ZEEBE_GRPCADDRESS)
                .preferRestOverGrpc(true)
                .restAddress(CAMUNDA_CLIENT_ZEEBE_RESTADDRESS)
                .credentialsProvider(provider)
                .build();
    }

    public CamundaClient createCamundaClient() {
        return createCamundaClient(AuthMethod.OIDC);
    }

    public enum AuthMethod {
        NONE,
        OIDC
    }
}